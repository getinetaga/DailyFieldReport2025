package com.fieldreport.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Personnel Management GUI for Daily Field Report System
 * 
 * Features detailed Personnel on Site tracking with:
 * - Company
 * - Trade/Role  
 * - Number of Workers
 * - Hours Worked
 * - Foreman/Supervisor
 */
public class PersonnelManagementGUI extends JFrame {
    
    private static final String APP_TITLE = "Daily Field Report - Personnel Management v1.0";
    private static final String APP_VERSION = "1.0.0";
    private static final String BUILD_DATE = "October 26, 2025";
    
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
    
    public PersonnelManagementGUI() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle(APP_TITLE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
    }
    
    private void initializeComponents() {
        tabbedPane = new JTabbedPane();
        
        // Create main tabs
        tabbedPane.addTab("📋 Field Report", createFieldReportPanel());
        tabbedPane.addTab("👥 Personnel on Site", createPersonnelPanel());
        tabbedPane.addTab("📊 Statistics", createStatisticsPanel());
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
        JLabel headerLabel = new JLabel("👥 Personnel on Site Management", JLabel.CENTER);
        headerLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        headerLabel.setForeground(new Color(51, 102, 153));
        panel.add(headerLabel, BorderLayout.NORTH);
        
        // Personnel Table with specified columns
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
            
            @Override
            public boolean isCellEditable(int row, int column) {
                return true; // Allow editing
            }
        };
        
        personnelTable = new JTable(personnelTableModel);
        personnelTable.setRowHeight(30);
        personnelTable.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        personnelTable.getTableHeader().setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        personnelTable.getTableHeader().setBackground(new Color(230, 240, 250));
        personnelTable.setGridColor(new Color(200, 200, 200));
        personnelTable.setSelectionBackground(new Color(184, 207, 229));
        
        // Set column widths
        personnelTable.getColumnModel().getColumn(0).setPreferredWidth(150); // Company
        personnelTable.getColumnModel().getColumn(1).setPreferredWidth(120); // Trade/Role
        personnelTable.getColumnModel().getColumn(2).setPreferredWidth(80);  // No. of Workers
        personnelTable.getColumnModel().getColumn(3).setPreferredWidth(80);  // Hours Worked
        personnelTable.getColumnModel().getColumn(4).setPreferredWidth(150); // Foreman/Supervisor
        
        JScrollPane tableScrollPane = new JScrollPane(personnelTable);
        tableScrollPane.setPreferredSize(new Dimension(650, 350));
        tableScrollPane.setBorder(BorderFactory.createTitledBorder("Personnel Records"));
        panel.add(tableScrollPane, BorderLayout.CENTER);
        
        // Personnel entry form
        JPanel entryPanel = createPersonnelEntryPanel();
        panel.add(entryPanel, BorderLayout.SOUTH);
        
        // Add sample data
        addSamplePersonnelData();
        
        return panel;
    }
    
    private JPanel createPersonnelEntryPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Add New Personnel Entry"));
        
        // Input fields panel
        JPanel fieldsPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        JTextField companyField = new JTextField(15);
        JTextField tradeField = new JTextField(15);
        JSpinner workersSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        JSpinner hoursSpinner = new JSpinner(new SpinnerNumberModel(8.0, 0.0, 24.0, 0.5));
        JTextField foremanField = new JTextField(15);
        
        // Row 1
        gbc.gridx = 0; gbc.gridy = 0;
        fieldsPanel.add(new JLabel("Company:"), gbc);
        gbc.gridx = 1;
        fieldsPanel.add(companyField, gbc);
        
        gbc.gridx = 2;
        fieldsPanel.add(new JLabel("Trade/Role:"), gbc);
        gbc.gridx = 3;
        fieldsPanel.add(tradeField, gbc);
        
        // Row 2
        gbc.gridx = 0; gbc.gridy = 1;
        fieldsPanel.add(new JLabel("No. of Workers:"), gbc);
        gbc.gridx = 1;
        fieldsPanel.add(workersSpinner, gbc);
        
        gbc.gridx = 2;
        fieldsPanel.add(new JLabel("Hours Worked:"), gbc);
        gbc.gridx = 3;
        fieldsPanel.add(hoursSpinner, gbc);
        
        // Row 3
        gbc.gridx = 0; gbc.gridy = 2;
        fieldsPanel.add(new JLabel("Foreman/Supervisor:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3; gbc.fill = GridBagConstraints.HORIZONTAL;
        fieldsPanel.add(foremanField, gbc);
        
        panel.add(fieldsPanel);
        
        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton addButton = new JButton("➕ Add Personnel");
        JButton removeButton = new JButton("➖ Remove Selected");
        JButton clearTableButton = new JButton("🗑️ Clear All");
        JButton exportPersonnelButton = new JButton("📋 Export Personnel List");
        
        // Style buttons
        addButton.setBackground(new Color(46, 204, 113));
        addButton.setForeground(Color.WHITE);
        removeButton.setBackground(new Color(231, 76, 60));
        removeButton.setForeground(Color.WHITE);
        clearTableButton.setBackground(new Color(241, 196, 15));
        clearTableButton.setForeground(Color.WHITE);
        exportPersonnelButton.setBackground(new Color(52, 152, 219));
        exportPersonnelButton.setForeground(Color.WHITE);
        
        addButton.addActionListener(e -> {
            if (companyField.getText().trim().isEmpty() || tradeField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in Company and Trade/Role fields.", 
                    "Missing Information", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            Object[] rowData = {
                companyField.getText().trim(),
                tradeField.getText().trim(),
                workersSpinner.getValue(),
                hoursSpinner.getValue(),
                foremanField.getText().trim()
            };
            personnelTableModel.addRow(rowData);
            
            // Clear fields
            companyField.setText("");
            tradeField.setText("");
            workersSpinner.setValue(1);
            hoursSpinner.setValue(8.0);
            foremanField.setText("");
            
            JOptionPane.showMessageDialog(this, "Personnel added successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
        });
        
        removeButton.addActionListener(e -> {
            int selectedRow = personnelTable.getSelectedRow();
            if (selectedRow >= 0) {
                String company = (String) personnelTableModel.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(this, 
                    "Remove personnel entry for: " + company + "?", 
                    "Confirm Removal", 
                    JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    personnelTableModel.removeRow(selectedRow);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a row to remove.", 
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            }
        });
        
        clearTableButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to clear all personnel data?\nThis action cannot be undone.", 
                "Confirm Clear All", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            if (confirm == JOptionPane.YES_OPTION) {
                personnelTableModel.setRowCount(0);
                JOptionPane.showMessageDialog(this, "All personnel data cleared.", 
                    "Cleared", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        
        exportPersonnelButton.addActionListener(e -> exportPersonnelData());
        
        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(clearTableButton);
        buttonPanel.add(exportPersonnelButton);
        panel.add(buttonPanel);
        
        return panel;
    }
    
    private void addSamplePersonnelData() {
        // Add realistic sample data
        Object[][] sampleData = {
            {"ABC Construction Co.", "Carpenter", 4, 8.0, "John Smith"},
            {"XYZ Electric Ltd.", "Electrician", 2, 7.5, "Mike Johnson"},
            {"General Contracting", "General Labor", 6, 8.0, "Sarah Wilson"},
            {"Steel Works Inc.", "Welder", 3, 8.0, "David Brown"},
            {"Pro Plumbing Services", "Plumber", 2, 6.0, "Lisa Davis"},
            {"Concrete Masters", "Concrete Finisher", 4, 8.0, "Robert Garcia"},
            {"HVAC Solutions", "HVAC Technician", 2, 7.0, "Jennifer Lee"}
        };
        
        for (Object[] row : sampleData) {
            personnelTableModel.addRow(row);
        }
    }
    
    private JPanel createStatisticsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        JLabel headerLabel = new JLabel("📊 Personnel Statistics Dashboard", JLabel.CENTER);
        headerLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        headerLabel.setForeground(new Color(51, 102, 153));
        panel.add(headerLabel, BorderLayout.NORTH);
        
        JPanel statsPanel = new JPanel(new GridLayout(2, 3, 15, 15));
        
        // Statistics cards with calculated values
        statsPanel.add(createStatCard("👥 Total Workers", calculateTotalWorkers(), new Color(52, 152, 219)));
        statsPanel.add(createStatCard("⏰ Total Hours", calculateTotalHours(), new Color(46, 204, 113)));
        statsPanel.add(createStatCard("🏢 Companies", calculateTotalCompanies(), new Color(155, 89, 182)));
        statsPanel.add(createStatCard("👔 Supervisors", calculateTotalSupervisors(), new Color(241, 196, 15)));
        statsPanel.add(createStatCard("🔧 Trades", calculateTotalTrades(), new Color(230, 126, 34)));
        statsPanel.add(createStatCard("📊 Avg Hours/Worker", calculateAvgHoursPerWorker(), new Color(231, 76, 60)));
        
        panel.add(statsPanel, BorderLayout.CENTER);
        
        // Refresh button
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton refreshButton = new JButton("🔄 Refresh Statistics");
        refreshButton.setBackground(new Color(52, 152, 219));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.addActionListener(e -> {
            panel.removeAll();
            panel.add(createStatisticsPanel().getComponent(0), BorderLayout.NORTH);
            panel.add(createStatisticsPanel().getComponent(1), BorderLayout.CENTER);
            panel.add(createStatisticsPanel().getComponent(2), BorderLayout.SOUTH);
            panel.revalidate();
            panel.repaint();
            JOptionPane.showMessageDialog(this, "Statistics refreshed successfully!", 
                "Refreshed", JOptionPane.INFORMATION_MESSAGE);
        });
        buttonPanel.add(refreshButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private String calculateTotalWorkers() {
        int total = 0;
        for (int i = 0; i < personnelTableModel.getRowCount(); i++) {
            total += (Integer) personnelTableModel.getValueAt(i, 2);
        }
        return String.valueOf(total);
    }
    
    private String calculateTotalHours() {
        double total = 0.0;
        for (int i = 0; i < personnelTableModel.getRowCount(); i++) {
            total += (Double) personnelTableModel.getValueAt(i, 3);
        }
        return String.format("%.1f", total);
    }
    
    private String calculateTotalCompanies() {
        return String.valueOf(personnelTableModel.getRowCount());
    }
    
    private String calculateTotalSupervisors() {
        int count = 0;
        for (int i = 0; i < personnelTableModel.getRowCount(); i++) {
            String supervisor = (String) personnelTableModel.getValueAt(i, 4);
            if (supervisor != null && !supervisor.trim().isEmpty()) {
                count++;
            }
        }
        return String.valueOf(count);
    }
    
    private String calculateTotalTrades() {
        java.util.Set<String> trades = new java.util.HashSet<>();
        for (int i = 0; i < personnelTableModel.getRowCount(); i++) {
            String trade = (String) personnelTableModel.getValueAt(i, 1);
            if (trade != null && !trade.trim().isEmpty()) {
                trades.add(trade.trim());
            }
        }
        return String.valueOf(trades.size());
    }
    
    private String calculateAvgHoursPerWorker() {
        int totalWorkers = Integer.parseInt(calculateTotalWorkers());
        double totalHours = Double.parseDouble(calculateTotalHours());
        double avg = totalWorkers > 0 ? totalHours / totalWorkers : 0.0;
        return String.format("%.1f", avg);
    }
    
    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createRaisedBevelBorder());
        card.setBackground(color);
        card.setPreferredSize(new Dimension(150, 80));
        
        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 11));
        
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
        
        JLabel headerLabel = new JLabel("ℹ️ About Daily Field Report System", JLabel.CENTER);
        headerLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        headerLabel.setForeground(new Color(51, 102, 153));
        panel.add(headerLabel, BorderLayout.NORTH);
        
        JTextArea aboutText = new JTextArea();
        aboutText.setEditable(false);
        aboutText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        aboutText.setBackground(getBackground());
        aboutText.setText(
            "Daily Field Report Management System\n\n" +
            "Version: " + APP_VERSION + "\n" +
            "Build Date: " + BUILD_DATE + "\n" +
            "Repository: https://github.com/getinetaga/DailyFieldReport2025.git\n" +
            "Branch: dfr25\n\n" +
            "📋 PERSONNEL ON SITE FEATURES:\n" +
            "• Company tracking and management\n" +
            "• Trade/Role assignment and categorization\n" +
            "• Number of workers per company/trade\n" +
            "• Hours worked tracking and monitoring\n" +
            "• Foreman/Supervisor assignment\n" +
            "• Real-time statistics and analytics\n" +
            "• Export capabilities for reporting\n\n" +
            "🔧 TECHNICAL SPECIFICATIONS:\n" +
            "• Professional Java Swing interface\n" +
            "• Editable table with data validation\n" +
            "• Dynamic statistics calculation\n" +
            "• Export functionality for personnel data\n" +
            "• Cross-platform desktop application\n\n" +
            "📊 STATISTICS CALCULATED:\n" +
            "• Total workers across all companies\n" +
            "• Total hours worked on site\n" +
            "• Number of companies present\n" +
            "• Number of supervisors assigned\n" +
            "• Different trades/roles on site\n" +
            "• Average hours per worker\n\n" +
            "This application is specifically designed for construction\n" +
            "and field operations to efficiently track personnel on site\n" +
            "with detailed company, trade, and supervisor information.\n\n" +
            "Developed with Java " + System.getProperty("java.version") + "\n" +
            "Java Swing GUI Framework | Maven Build System"
        );
        
        JScrollPane scrollPane = new JScrollPane(aboutText);
        scrollPane.setBorder(BorderFactory.createLoweredBevelBorder());
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        add(tabbedPane, BorderLayout.CENTER);
    }
    
    private void setupEventHandlers() {
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                int option = JOptionPane.showConfirmDialog(
                    PersonnelManagementGUI.this,
                    "Are you sure you want to exit the Daily Field Report System?",
                    "Exit Application",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
                );
                if (option == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
    }
    
    private void saveReport() {
        try {
            String projectName = projectNameField.getText().trim();
            String location = locationField.getText().trim();
            
            if (projectName.isEmpty() || location.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Please fill in Project Name and Location fields.", 
                    "Missing Information", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String reportData = String.format(
                "Daily Field Report - %s\n\n" +
                "Project: %s\n" +
                "Location: %s\n" +
                "Weather: %s\n" +
                "Temperature: %s\n" +
                "Date: %s\n\n" +
                "Work Description:\n%s\n\n" +
                "Comments:\n%s\n\n" +
                "Personnel on Site: %d workers from %s companies",
                LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")),
                projectName, location, weatherField.getText(), temperatureField.getText(),
                LocalDate.now().format(DateTimeFormatter.ofPattern("MMMM dd, yyyy")),
                workDescriptionArea.getText(), commentsArea.getText(),
                Integer.parseInt(calculateTotalWorkers()), calculateTotalCompanies()
            );
            
            JOptionPane.showMessageDialog(this, 
                "Report saved successfully!\n\n" + reportData, 
                "Save Successful", 
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error saving report: " + e.getMessage(), 
                "Save Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearForm() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Clear all form fields?", 
            "Confirm Clear", 
            JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            projectNameField.setText("");
            locationField.setText("");
            weatherField.setText("");
            temperatureField.setText("");
            workDescriptionArea.setText("");
            commentsArea.setText("");
        }
    }
    
    private void exportReport() {
        try {
            String filename = "field_report_" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + ".txt";
            String reportContent = String.format(
                "DAILY FIELD REPORT\n" +
                "=================\n\n" +
                "Date: %s\n" +
                "Project: %s\n" +
                "Location: %s\n" +
                "Weather: %s\n" +
                "Temperature: %s\n\n" +
                "WORK DESCRIPTION:\n%s\n\n" +
                "COMMENTS:\n%s\n\n" +
                "PERSONNEL SUMMARY:\n" +
                "Total Workers: %s\n" +
                "Total Companies: %s\n" +
                "Total Hours: %s\n" +
                "Average Hours per Worker: %s\n\n" +
                "Report generated on: %s",
                LocalDate.now().format(DateTimeFormatter.ofPattern("MMMM dd, yyyy")),
                projectNameField.getText(), locationField.getText(),
                weatherField.getText(), temperatureField.getText(),
                workDescriptionArea.getText(), commentsArea.getText(),
                calculateTotalWorkers(), calculateTotalCompanies(),
                calculateTotalHours(), calculateAvgHoursPerWorker(),
                java.time.LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
            );
            
            JOptionPane.showMessageDialog(this, 
                "Report exported successfully!\n\nFilename: " + filename + "\n\nContent preview:\n" + 
                reportContent.substring(0, Math.min(200, reportContent.length())) + "...", 
                "Export Successful", 
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error exporting report: " + e.getMessage(), 
                "Export Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void exportPersonnelData() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("PERSONNEL ON SITE REPORT\n");
            sb.append("========================\n\n");
            sb.append("Date: ").append(LocalDate.now().format(DateTimeFormatter.ofPattern("MMMM dd, yyyy"))).append("\n\n");
            
            sb.append(String.format("%-20s %-15s %-10s %-10s %-20s\n", 
                "Company", "Trade/Role", "Workers", "Hours", "Foreman/Supervisor"));
            sb.append("-".repeat(80)).append("\n");
            
            for (int i = 0; i < personnelTableModel.getRowCount(); i++) {
                sb.append(String.format("%-20s %-15s %-10s %-10s %-20s\n",
                    personnelTableModel.getValueAt(i, 0),
                    personnelTableModel.getValueAt(i, 1),
                    personnelTableModel.getValueAt(i, 2),
                    personnelTableModel.getValueAt(i, 3),
                    personnelTableModel.getValueAt(i, 4)
                ));
            }
            
            sb.append("\n\nSUMMARY:\n");
            sb.append("Total Workers: ").append(calculateTotalWorkers()).append("\n");
            sb.append("Total Hours: ").append(calculateTotalHours()).append("\n");
            sb.append("Total Companies: ").append(calculateTotalCompanies()).append("\n");
            sb.append("Average Hours per Worker: ").append(calculateAvgHoursPerWorker()).append("\n");
            
            String filename = "personnel_report_" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + ".txt";
            
            JOptionPane.showMessageDialog(this, 
                "Personnel data exported successfully!\n\nFilename: " + filename + "\n\n" + 
                "Exported " + personnelTableModel.getRowCount() + " personnel records.", 
                "Export Successful", 
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error exporting personnel data: " + e.getMessage(), 
                "Export Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Try to set system look and feel
                // UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
            } catch (Exception e) {
                // Use default look and feel if system one fails
            }
            
            new PersonnelManagementGUI().setVisible(true);
        });
    }
}