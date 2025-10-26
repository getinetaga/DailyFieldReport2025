package com.fieldreport.gui;

import com.fieldreport.model.FieldReport;
import com.fieldreport.service.FieldReportService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.util.List;

/**
 * Report List Panel
 * 
 * Displays a list of all field reports with filtering and viewing capabilities
 */
public class ReportListPanel extends JPanel {
    
    private final FieldReportService fieldReportService;
    private JTable reportTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JComboBox<String> filterCombo;
    
    public ReportListPanel(FieldReportService fieldReportService) {
        this.fieldReportService = fieldReportService;
        initializeUI();
        loadReports();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Create header panel
        add(createHeaderPanel(), BorderLayout.NORTH);
        
        // Create table
        add(createTablePanel(), BorderLayout.CENTER);
        
        // Create button panel
        add(createButtonPanel(), BorderLayout.SOUTH);
    }
    
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(0, 0, 15, 0));
        
        // Title
        JLabel titleLabel = new JLabel("📋 Field Reports");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titleLabel, BorderLayout.WEST);
        
        // Search and filter panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        searchPanel.add(new JLabel("Filter:"));
        filterCombo = new JComboBox<>(new String[]{"All Reports", "Today", "This Week", "This Month"});
        filterCombo.addActionListener(e -> filterReports());
        searchPanel.add(filterCombo);
        
        searchPanel.add(Box.createHorizontalStrut(10));
        searchPanel.add(new JLabel("Search:"));
        searchField = new JTextField(15);
        searchField.addActionListener(e -> searchReports());
        searchPanel.add(searchField);
        
        JButton searchButton = new JButton("🔍");
        searchButton.addActionListener(e -> searchReports());
        searchPanel.add(searchButton);
        
        panel.add(searchPanel, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Create table model
        String[] columnNames = {"Date", "Reporter", "Project", "Location", "Work Description"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        
        // Create table
        reportTable = new JTable(tableModel);
        reportTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        reportTable.getTableHeader().setReorderingAllowed(false);
        reportTable.setRowHeight(25);
        
        // Set column widths
        reportTable.getColumnModel().getColumn(0).setPreferredWidth(100);
        reportTable.getColumnModel().getColumn(1).setPreferredWidth(120);
        reportTable.getColumnModel().getColumn(2).setPreferredWidth(150);
        reportTable.getColumnModel().getColumn(3).setPreferredWidth(120);
        reportTable.getColumnModel().getColumn(4).setPreferredWidth(250);
        
        // Add double-click listener
        reportTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    viewSelectedReport();
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(reportTable);
        scrollPane.setPreferredSize(new Dimension(800, 400));
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        JButton viewButton = new JButton("👁️ View Report");
        viewButton.addActionListener(e -> viewSelectedReport());
        
        JButton refreshButton = new JButton("🔄 Refresh");
        refreshButton.addActionListener(e -> refreshReportList());
        
        panel.add(viewButton);
        panel.add(refreshButton);
        
        return panel;
    }
    
    public void refreshReportList() {
        loadReports();
    }
    
    private void loadReports() {
        tableModel.setRowCount(0); // Clear existing data
        
        List<FieldReport> reports = fieldReportService.getAllReports();
        for (FieldReport report : reports) {
            Object[] rowData = {
                report.getDate(),
                report.getReporterName() != null ? report.getReporterName() : "N/A",
                report.getProjectName() != null ? report.getProjectName() : "N/A",
                report.getLocation() != null ? report.getLocation() : "N/A",
                truncateText(report.getWorkDescription(), 50)
            };
            tableModel.addRow(rowData);
        }
    }
    
    private void filterReports() {
        String filter = (String) filterCombo.getSelectedItem();
        tableModel.setRowCount(0);
        
        List<FieldReport> reports;
        LocalDate today = LocalDate.now();
        
        switch (filter) {
            case "Today":
                reports = fieldReportService.getReportsByDate(today);
                break;
            case "This Week":
                reports = fieldReportService.getAllReports().stream()
                        .filter(r -> r.getDate().isAfter(today.minusDays(7)))
                        .toList();
                break;
            case "This Month":
                reports = fieldReportService.getAllReports().stream()
                        .filter(r -> r.getDate().isAfter(today.minusDays(30)))
                        .toList();
                break;
            default:
                reports = fieldReportService.getAllReports();
                break;
        }
        
        for (FieldReport report : reports) {
            Object[] rowData = {
                report.getDate(),
                report.getReporterName() != null ? report.getReporterName() : "N/A",
                report.getProjectName() != null ? report.getProjectName() : "N/A",
                report.getLocation() != null ? report.getLocation() : "N/A",
                truncateText(report.getWorkDescription(), 50)
            };
            tableModel.addRow(rowData);
        }
    }
    
    private void searchReports() {
        String searchText = searchField.getText().trim();
        if (searchText.isEmpty()) {
            loadReports();
            return;
        }
        
        tableModel.setRowCount(0);
        
        List<FieldReport> reports = fieldReportService.getAllReports().stream()
                .filter(r -> 
                    (r.getReporterName() != null && r.getReporterName().toLowerCase().contains(searchText.toLowerCase())) ||
                    (r.getProjectName() != null && r.getProjectName().toLowerCase().contains(searchText.toLowerCase())) ||
                    (r.getLocation() != null && r.getLocation().toLowerCase().contains(searchText.toLowerCase())) ||
                    (r.getWorkDescription() != null && r.getWorkDescription().toLowerCase().contains(searchText.toLowerCase()))
                )
                .toList();
        
        for (FieldReport report : reports) {
            Object[] rowData = {
                report.getDate(),
                report.getReporterName() != null ? report.getReporterName() : "N/A",
                report.getProjectName() != null ? report.getProjectName() : "N/A",
                report.getLocation() != null ? report.getLocation() : "N/A",
                truncateText(report.getWorkDescription(), 50)
            };
            tableModel.addRow(rowData);
        }
    }
    
    private void viewSelectedReport() {
        int selectedRow = reportTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a report to view.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Get the selected report data
        String reporterName = (String) tableModel.getValueAt(selectedRow, 1);
        String projectName = (String) tableModel.getValueAt(selectedRow, 2);
        LocalDate date = (LocalDate) tableModel.getValueAt(selectedRow, 0);
        
        // Find the actual report (simplified approach)
        List<FieldReport> reports = fieldReportService.getAllReports();
        FieldReport selectedReport = reports.stream()
                .filter(r -> r.getDate().equals(date) && 
                           r.getReporterName().equals(reporterName) && 
                           r.getProjectName().equals(projectName))
                .findFirst()
                .orElse(null);
        
        if (selectedReport != null) {
            showReportDetailDialog(selectedReport);
        }
    }
    
    private void showReportDetailDialog(FieldReport report) {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Report Details", true);
        dialog.setSize(600, 500);
        dialog.setLocationRelativeTo(this);
        
        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setText(formatReportDetails(report));
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        dialog.add(scrollPane, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dialog.dispose());
        buttonPanel.add(closeButton);
        
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private String formatReportDetails(FieldReport report) {
        StringBuilder details = new StringBuilder();
        details.append("DAILY FIELD REPORT DETAILS\n");
        details.append("=====================================\n\n");
        
        details.append("BASIC INFORMATION:\n");
        details.append("Date: ").append(report.getDate()).append("\n");
        details.append("Reporter: ").append(report.getReporterName() != null ? report.getReporterName() : "N/A").append("\n");
        details.append("Location: ").append(report.getLocation() != null ? report.getLocation() : "N/A").append("\n");
        details.append("Project: ").append(report.getProjectName() != null ? report.getProjectName() : "N/A").append("\n");
        details.append("Project Number: ").append(report.getProjectNumber() != null ? report.getProjectNumber() : "N/A").append("\n\n");
        
        details.append("WEATHER CONDITIONS:\n");
        details.append("Morning: ").append(report.getWeatherConditionsAM() != null ? report.getWeatherConditionsAM() : "N/A").append("\n");
        details.append("Evening: ").append(report.getWeatherConditionsPM() != null ? report.getWeatherConditionsPM() : "N/A").append("\n");
        details.append("High Temperature: ").append(report.getHighTemperature()).append("°F\n");
        details.append("Low Temperature: ").append(report.getLowTemperature()).append("°F\n\n");
        
        details.append("WORK DESCRIPTION:\n");
        details.append(report.getWorkDescription() != null ? report.getWorkDescription() : "No work description provided.").append("\n\n");
        
        if (report.getNotes() != null && !report.getNotes().trim().isEmpty()) {
            details.append("NOTES:\n");
            details.append(report.getNotes()).append("\n\n");
        }
        
        details.append("SAFETY INFORMATION:\n");
        details.append("Safety Meeting Held: ").append(report.isSafetyMeetingHeld() ? "Yes" : "No").append("\n");
        details.append("Incidents Occurred: ").append(report.isIncidentsOccurred() ? "Yes" : "No").append("\n\n");
        
        details.append("SIGNATURE:\n");
        details.append("Digital Signature: ").append(report.getDigitalSignature() != null ? report.getDigitalSignature() : "N/A").append("\n");
        details.append("Created: ").append(report.getCreatedAt()).append("\n");
        
        return details.toString();
    }
    
    private String truncateText(String text, int maxLength) {
        if (text == null) return "N/A";
        if (text.length() <= maxLength) return text;
        return text.substring(0, maxLength - 3) + "...";
    }
}