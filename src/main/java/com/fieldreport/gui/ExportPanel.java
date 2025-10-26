package com.fieldreport.gui;

import com.fieldreport.model.FieldReport;
import com.fieldreport.service.FieldReportService;
import com.fieldreport.service.ReportExportService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

/**
 * Export Panel
 * 
 * Provides export functionality for field reports
 */
public class ExportPanel extends JPanel {
    
    private final FieldReportService fieldReportService;
    private final ReportExportService exportService;
    private JList<FieldReport> reportsList;
    private DefaultListModel<FieldReport> listModel;
    
    public ExportPanel(FieldReportService fieldReportService, ReportExportService exportService) {
        this.fieldReportService = fieldReportService;
        this.exportService = exportService;
        initializeUI();
        refreshData();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("📥 Export Reports");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBorder(new EmptyBorder(0, 0, 20, 0));
        add(titleLabel, BorderLayout.NORTH);
        
        // Main content
        add(createMainPanel(), BorderLayout.CENTER);
        
        // Button panel
        add(createButtonPanel(), BorderLayout.SOUTH);
    }
    
    private JPanel createMainPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Instructions
        JLabel instructionsLabel = new JLabel("<html><b>Select reports to export:</b><br>" +
                "• Use Ctrl+Click to select multiple reports<br>" +
                "• Use Shift+Click to select a range<br>" +
                "• Choose export format and click Export</html>");
        instructionsLabel.setBorder(new EmptyBorder(0, 0, 15, 0));
        panel.add(instructionsLabel, BorderLayout.NORTH);
        
        // Reports list
        listModel = new DefaultListModel<>();
        reportsList = new JList<>(listModel);
        reportsList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        reportsList.setCellRenderer(new ReportListCellRenderer());
        
        JScrollPane scrollPane = new JScrollPane(reportsList);
        scrollPane.setPreferredSize(new Dimension(600, 300));
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        JButton exportHtmlButton = new JButton("📄 Export as HTML");
        exportHtmlButton.setPreferredSize(new Dimension(160, 35));
        exportHtmlButton.addActionListener(this::exportToHTML);
        
        JButton exportTextButton = new JButton("📝 Export as Text");
        exportTextButton.setPreferredSize(new Dimension(160, 35));
        exportTextButton.addActionListener(this::exportToText);
        
        JButton exportAllHtmlButton = new JButton("📚 Export All (HTML)");
        exportAllHtmlButton.setPreferredSize(new Dimension(160, 35));
        exportAllHtmlButton.addActionListener(this::exportAllToHTML);
        
        JButton refreshButton = new JButton("🔄 Refresh");
        refreshButton.addActionListener(e -> refreshData());
        
        panel.add(exportHtmlButton);
        panel.add(exportTextButton);
        panel.add(exportAllHtmlButton);
        panel.add(refreshButton);
        
        return panel;
    }
    
    public void refreshData() {
        listModel.clear();
        List<FieldReport> reports = fieldReportService.getAllReports();
        for (FieldReport report : reports) {
            listModel.addElement(report);
        }
    }
    
    private void exportToHTML(ActionEvent e) {
        List<FieldReport> selectedReports = reportsList.getSelectedValuesList();
        if (selectedReports.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select at least one report to export.",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            if (selectedReports.size() == 1) {
                String filename = exportService.exportToHTML(selectedReports.get(0));
                showExportSuccess("HTML", filename);
            } else {
                String filename = exportService.exportMultipleToHTML(selectedReports);
                showExportSuccess("HTML", filename);
            }
        } catch (Exception ex) {
            showExportError("HTML", ex.getMessage());
        }
    }
    
    private void exportToText(ActionEvent e) {
        List<FieldReport> selectedReports = reportsList.getSelectedValuesList();
        if (selectedReports.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select at least one report to export.",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (selectedReports.size() > 1) {
            JOptionPane.showMessageDialog(this, "Text export supports only one report at a time.\nPlease select a single report.",
                    "Multiple Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            String filename = exportService.exportToText(selectedReports.get(0));
            showExportSuccess("Text", filename);
        } catch (Exception ex) {
            showExportError("Text", ex.getMessage());
        }
    }
    
    private void exportAllToHTML(ActionEvent e) {
        List<FieldReport> allReports = fieldReportService.getAllReports();
        if (allReports.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No reports available to export.",
                    "No Reports", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        try {
            String filename = exportService.exportMultipleToHTML(allReports);
            showExportSuccess("HTML (All Reports)", filename);
        } catch (Exception ex) {
            showExportError("HTML", ex.getMessage());
        }
    }
    
    private void showExportSuccess(String format, String filename) {
        JOptionPane.showMessageDialog(this,
                String.format("Export successful!\n\nFormat: %s\nFile: %s\n\nThe file has been saved to the exports directory.",
                        format, filename),
                "Export Successful",
                JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void showExportError(String format, String error) {
        JOptionPane.showMessageDialog(this,
                String.format("Export failed!\n\nFormat: %s\nError: %s", format, error),
                "Export Error",
                JOptionPane.ERROR_MESSAGE);
    }
    
    /**
     * Custom cell renderer for the reports list
     */
    private static class ReportListCellRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                boolean isSelected, boolean cellHasFocus) {
            
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            
            if (value instanceof FieldReport report) {
                setText(String.format("<html><b>%s</b> - %s<br><small>%s | %s</small></html>",
                        report.getDate(),
                        report.getProjectName() != null ? report.getProjectName() : "No Project",
                        report.getReporterName() != null ? report.getReporterName() : "No Reporter",
                        report.getLocation() != null ? report.getLocation() : "No Location"));
                
                setIcon(new ImageIcon()); // You could add a small icon here
            }
            
            return this;
        }
    }
}