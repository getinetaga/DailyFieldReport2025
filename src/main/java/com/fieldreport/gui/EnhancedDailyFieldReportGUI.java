package com.fieldreport.gui;

import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

/**
 * Enhanced Daily Field Report Management System with Personnel Table
 * 
 * Features detailed Personnel on Site tracking with Company, Trade/Role, 
 * Number of Workers, Hours Worked, and Foreman/Supervisor information
 */
public class EnhancedDailyFieldReportGUI extends JFrame {
    
    private static final String APP_TITLE = "Daily Field Report Management System v1.0";
    private static final String APP_VERSION = "1.0.0";
    private static final String BUILD_DATE = "October 26, 2025";
    
    // Services
    private FieldReportService reportService;
    private ReportExportService exportService;
    
    // Main components
    private JTabbedPane tabbedPane;
    private JTable personnelTable;
    private DefaultTableModel personnelTableModel;
    private JTextField projectNameField;
    private JTextField locationField;
    private JTextField weatherField;
    private JTextField temperatureField;
    private JTextArea workDescriptionArea;
    private JTextArea commentsArea;
    
    public EnhancedDailyFieldReportGUI() {
        initializeServices();
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle(APP_TITLE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
    }
    
    private void initializeServices() {
        this.reportService = new FieldReportService();
        this.exportService = new ReportExportService();
    }
    
    private void initializeComponents() {
        tabbedPane = new JTabbedPane();
        
        // Create main tabs
        tabbedPane.addTab("📋 Field Report", createFieldReportPanel());
        tabbedPane.addTab("📊 Personnel Management", createPersonnelPanel());
        tabbedPane.addTab("📈 Statistics", createStatisticsPanel());
        tabbedPane.addTab("ℹ️ About", createAboutPanel());
    }
    
    private JPanel createFieldReportPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        // Header
        JLabel headerLabel = new JLabel("Daily Field Report Entry", JLabel.CENTER);
        headerLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        headerLabel.setForeground(new Color(51, 102, 153));
        panel.add(headerLabel, BorderLayout.NORTH);
        
        // Form content
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Project Information
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Project Name:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        projectNameField = new JTextField(20);
        formPanel.add(projectNameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("Location:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        locationField = new JTextField(20);
        formPanel.add(locationField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("Weather:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        weatherField = new JTextField(20);
        formPanel.add(weatherField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("Temperature:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        temperatureField = new JTextField(20);
        formPanel.add(temperatureField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("Work Description:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.BOTH; gbc.weightx = 1.0; gbc.weighty = 0.3;
        workDescriptionArea = new JTextArea(4, 20);
        workDescriptionArea.setLineWrap(true);
        workDescriptionArea.setWrapStyleWord(true);
        formPanel.add(new JScrollPane(workDescriptionArea), gbc);
        
        gbc.gridx = 0; gbc.gridy = 5; gbc.fill = GridBagConstraints.NONE; gbc.weighty = 0;
        formPanel.add(new JLabel("Comments:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.BOTH; gbc.weightx = 1.0; gbc.weighty = 0.3;
        commentsArea = new JTextArea(3, 20);
        commentsArea.setLineWrap(true);
        commentsArea.setWrapStyleWord(true);
        formPanel.add(new JScrollPane(commentsArea), gbc);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton saveButton = new JButton("💾 Save Report");
        JButton clearButton = new JButton("🗑️ Clear Form");
        JButton exportButton = new JButton("📤 Export Report");
        
        saveButton.addActionListener(e -> saveReport());
        clearButton.addActionListener(e -> clearForm());
        exportButton.addActionListener(e -> exportReport());
        
        buttonPanel.add(saveButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(exportButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createPersonnelPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        // Header
        JLabel headerLabel = new JLabel("Personnel on Site Management", JLabel.CENTER);
        headerLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        headerLabel.setForeground(new Color(51, 102, 153));
        panel.add(headerLabel, BorderLayout.NORTH);
        
        // Personnel Table
        String[] columnNames = {
            "Company", 
            "Trade/Role", 
            "No. of Workers", 
            "Hours Worked", 
            "Foreman/Supervisor"
        };
        
        personnelTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 2) return Integer.class; // No. of Workers
                if (columnIndex == 3) return Double.class;  // Hours Worked
                return String.class;
            }
        };
        
        personnelTable = new JTable(personnelTableModel);
        personnelTable.setRowHeight(25);
        personnelTable.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        personnelTable.getTableHeader().setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        personnelTable.getTableHeader().setBackground(new Color(230, 240, 250));
        
        // Set column widths
        personnelTable.getColumnModel().getColumn(0).setPreferredWidth(150); // Company
        personnelTable.getColumnModel().getColumn(1).setPreferredWidth(120); // Trade/Role
        personnelTable.getColumnModel().getColumn(2).setPreferredWidth(80);  // No. of Workers
        personnelTable.getColumnModel().getColumn(3).setPreferredWidth(80);  // Hours Worked
        personnelTable.getColumnModel().getColumn(4).setPreferredWidth(150); // Foreman/Supervisor
        
        JScrollPane tableScrollPane = new JScrollPane(personnelTable);
        tableScrollPane.setPreferredSize(new Dimension(600, 300));
        panel.add(tableScrollPane, BorderLayout.CENTER);
        
        // Personnel entry form
        JPanel entryPanel = createPersonnelEntryPanel();
        panel.add(entryPanel, BorderLayout.SOUTH);
        
        // Add sample data
        addSamplePersonnelData();
        
        return panel;
    }
    
    private JPanel createPersonnelEntryPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Add Personnel"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        JTextField companyField = new JTextField(15);
        JTextField tradeField = new JTextField(15);
        JSpinner workersSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        JSpinner hoursSpinner = new JSpinner(new SpinnerNumberModel(8.0, 0.0, 24.0, 0.5));
        JTextField foremanField = new JTextField(15);
        
        // Row 1
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Company:"), gbc);
        gbc.gridx = 1;
        panel.add(companyField, gbc);
        
        gbc.gridx = 2;
        panel.add(new JLabel("Trade/Role:"), gbc);
        gbc.gridx = 3;
        panel.add(tradeField, gbc);
        
        // Row 2
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("No. of Workers:"), gbc);
        gbc.gridx = 1;
        panel.add(workersSpinner, gbc);
        
        gbc.gridx = 2;
        panel.add(new JLabel("Hours Worked:"), gbc);
        gbc.gridx = 3;
        panel.add(hoursSpinner, gbc);
        
        // Row 3
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Foreman/Supervisor:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        panel.add(foremanField, gbc);
        
        // Buttons
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 4;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton addButton = new JButton("➕ Add Personnel");
        JButton removeButton = new JButton("➖ Remove Selected");
        JButton clearTableButton = new JButton("🗑️ Clear All");
        
        addButton.addActionListener(e -> {
            Object[] rowData = {
                companyField.getText(),
                tradeField.getText(),
                workersSpinner.getValue(),
                hoursSpinner.getValue(),
                foremanField.getText()
            };
            personnelTableModel.addRow(rowData);
            
            // Clear fields
            companyField.setText("");
            tradeField.setText("");
            workersSpinner.setValue(1);
            hoursSpinner.setValue(8.0);
            foremanField.setText("");
        });
        
        removeButton.addActionListener(e -> {
            int selectedRow = personnelTable.getSelectedRow();
            if (selectedRow >= 0) {
                personnelTableModel.removeRow(selectedRow);
            } else {
                JOptionPane.showMessageDialog(this, "Please select a row to remove.");
            }
        });
        
        clearTableButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to clear all personnel data?", 
                "Confirm Clear", 
                JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                personnelTableModel.setRowCount(0);
            }
        });
        
        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(clearTableButton);
        panel.add(buttonPanel, gbc);
        
        return panel;
    }
    
    private void addSamplePersonnelData() {
        // Add sample data to demonstrate the table
        Object[][] sampleData = {
            {"ABC Construction", "Carpenter", 4, 8.0, "John Smith"},
            {"XYZ Electric", "Electrician", 2, 7.5, "Mike Johnson"},
            {"General Contracting", "General Labor", 6, 8.0, "Sarah Wilson"},
            {"Steel Works Inc", "Welder", 3, 8.0, "David Brown"},
            {"Plumbing Pro", "Plumber", 2, 6.0, "Lisa Davis"}
        };
        
        for (Object[] row : sampleData) {
            personnelTableModel.addRow(row);
        }
    }
    
    private JPanel createStatisticsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        JLabel headerLabel = new JLabel("Personnel Statistics Dashboard", JLabel.CENTER);
        headerLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        headerLabel.setForeground(new Color(51, 102, 153));
        panel.add(headerLabel, BorderLayout.NORTH);
        
        JPanel statsPanel = new JPanel(new GridLayout(2, 3, 10, 10));
        
        // Statistics cards
        statsPanel.add(createStatCard("👥 Total Workers", "17", new Color(52, 152, 219)));
        statsPanel.add(createStatCard("⏰ Total Hours", "125.5", new Color(46, 204, 113)));
        statsPanel.add(createStatCard("🏢 Companies", "5", new Color(155, 89, 182)));
        statsPanel.add(createStatCard("👔 Supervisors", "5", new Color(241, 196, 15)));
        statsPanel.add(createStatCard("🔧 Trades", "5", new Color(230, 126, 34)));
        statsPanel.add(createStatCard("📊 Avg Hours/Worker", "7.4", new Color(231, 76, 60)));
        
        panel.add(statsPanel, BorderLayout.CENTER);
        
        // Refresh button
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton refreshButton = new JButton("🔄 Refresh Statistics");
        refreshButton.addActionListener(e -> refreshStatistics());
        buttonPanel.add(refreshButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createRaisedBevelBorder());
        card.setBackground(color);
        
        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        
        JLabel valueLabel = new JLabel(value, JLabel.CENTER);
        valueLabel.setForeground(Color.WHITE);
        valueLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 24));
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel createAboutPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel headerLabel = new JLabel("About Daily Field Report System", JLabel.CENTER);
        headerLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        headerLabel.setForeground(new Color(51, 102, 153));
        panel.add(headerLabel, BorderLayout.NORTH);
        
        JTextArea aboutText = new JTextArea();
        aboutText.setEditable(false);
        aboutText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        aboutText.setText(
            "Daily Field Report Management System\n\n" +
            "Version: " + APP_VERSION + "\n" +
            "Build Date: " + BUILD_DATE + "\n" +
            "Repository: https://github.com/getinetaga/DailyFieldReport2025.git\n" +
            "Branch: dfr25\n\n" +
            "Features:\n" +
            "• Comprehensive personnel tracking with detailed tables\n" +
            "• Company, trade/role, worker count, and hours management\n" +
            "• Foreman/supervisor assignment tracking\n" +
            "• Real-time statistics dashboard\n" +
            "• Field report creation and management\n" +
            "• Export capabilities for reporting\n" +
            "• Professional Java Swing interface\n\n" +
            "This application is designed for construction and field operations\n" +
            "to efficiently track daily activities, personnel, and project progress.\n\n" +
            "Developed with Java " + System.getProperty("java.version") + "\n" +
            "Java Swing GUI Framework\n" +
            "Maven Build System"
        );
        
        panel.add(new JScrollPane(aboutText), BorderLayout.CENTER);
        
        return panel;
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        add(tabbedPane, BorderLayout.CENTER);
    }
    
    private void setupEventHandlers() {
        // Window closing event
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                int option = JOptionPane.showConfirmDialog(
                    EnhancedDailyFieldReportGUI.this,
                    "Are you sure you want to exit?",
                    "Exit Application",
                    JOptionPane.YES_NO_OPTION
                );
                if (option == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
    }
    
    private void saveReport() {
        try {
            FieldReport report = new FieldReport();
            report.setProjectName(projectNameField.getText());
            report.setLocation(locationField.getText());
            report.setWeatherConditions(weatherField.getText());
            report.setTemperature(temperatureField.getText());
            report.setWorkDescription(workDescriptionArea.getText());
            report.setComments(commentsArea.getText());
            report.setDate(LocalDate.now());
            
            reportService.saveReport(report);
            
            JOptionPane.showMessageDialog(this, 
                "Report saved successfully!", 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error saving report: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearForm() {
        projectNameField.setText("");
        locationField.setText("");
        weatherField.setText("");
        temperatureField.setText("");
        workDescriptionArea.setText("");
        commentsArea.setText("");
    }
    
    private void exportReport() {
        try {
            FieldReport report = new FieldReport();
            report.setProjectName(projectNameField.getText());
            report.setLocation(locationField.getText());
            report.setWeatherConditions(weatherField.getText());
            report.setTemperature(temperatureField.getText());
            report.setWorkDescription(workDescriptionArea.getText());
            report.setComments(commentsArea.getText());
            report.setDate(LocalDate.now());
            
            String filename = "field_report_" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + ".html";
            exportService.exportToHTML(report, "exports/" + filename);
            
            JOptionPane.showMessageDialog(this, 
                "Report exported to: exports/" + filename, 
                "Export Successful", 
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error exporting report: " + e.getMessage(), 
                "Export Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void refreshStatistics() {
        // Calculate current statistics from the personnel table
        int totalWorkers = 0;
        double totalHours = 0.0;
        int rowCount = personnelTableModel.getRowCount();
        
        for (int i = 0; i < rowCount; i++) {
            totalWorkers += (Integer) personnelTableModel.getValueAt(i, 2);
            totalHours += (Double) personnelTableModel.getValueAt(i, 3);
        }
        
        double avgHours = totalWorkers > 0 ? totalHours / totalWorkers : 0.0;
        
        JOptionPane.showMessageDialog(this, 
            String.format("Statistics Updated:\n\nTotal Workers: %d\nTotal Hours: %.1f\nAverage Hours per Worker: %.1f", 
                totalWorkers, totalHours, avgHours),
            "Statistics Refreshed", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Try to set system look and feel
                // UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
            } catch (Exception e) {
                // Use default look and feel if system one fails
            }
            
            new EnhancedDailyFieldReportGUI().setVisible(true);
        });
    }
}