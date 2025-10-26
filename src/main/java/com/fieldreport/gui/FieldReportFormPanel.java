package com.fieldreport.gui;

import com.fieldreport.model.*;
import com.fieldreport.service.FieldReportService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

/**
 * Field Report Form Panel
 * 
 * Provides a comprehensive form interface for creating new field reports
 */
public class FieldReportFormPanel extends JPanel {
    
    private final FieldReportService fieldReportService;
    
    // Form Components
    private JTextField reporterNameField;
    private JTextField locationField;
    private JTextField projectNameField;
    private JTextField projectNumberField;
    private JComboBox<String> weatherAMCombo;
    private JComboBox<String> weatherPMCombo;
    private JSpinner highTempSpinner;
    private JSpinner lowTempSpinner;
    private JTextArea workDescriptionArea;
    private JTextArea notesArea;
    private JCheckBox safetyMeetingCheck;
    private JCheckBox incidentsCheck;
    private JTextField signatureField;
    
    public FieldReportFormPanel(FieldReportService fieldReportService) {
        this.fieldReportService = fieldReportService;
        initializeUI();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Create main scroll pane
        JScrollPane scrollPane = new JScrollPane(createFormPanel());
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        
        add(scrollPane, BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);
    }
    
    private JPanel createFormPanel() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        
        // Basic Information Section
        mainPanel.add(createBasicInfoPanel());
        mainPanel.add(Box.createVerticalStrut(15));
        
        // Weather Section
        mainPanel.add(createWeatherPanel());
        mainPanel.add(Box.createVerticalStrut(15));
        
        // Work Description Section
        mainPanel.add(createWorkPanel());
        mainPanel.add(Box.createVerticalStrut(15));
        
        // Safety Section
        mainPanel.add(createSafetyPanel());
        mainPanel.add(Box.createVerticalStrut(15));
        
        // Signature Section
        mainPanel.add(createSignaturePanel());
        
        return mainPanel;
    }
    
    private JPanel createBasicInfoPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), 
                "📋 Basic Information", 
                TitledBorder.LEFT, 
                TitledBorder.TOP));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Reporter Name
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Reporter Name *:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        reporterNameField = new JTextField(20);
        panel.add(reporterNameField, gbc);
        
        // Location
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        panel.add(new JLabel("Location *:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        locationField = new JTextField(20);
        panel.add(locationField, gbc);
        
        // Project Name
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        panel.add(new JLabel("Project Name *:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        projectNameField = new JTextField(20);
        panel.add(projectNameField, gbc);
        
        // Project Number
        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        panel.add(new JLabel("Project Number:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        projectNumberField = new JTextField(20);
        panel.add(projectNumberField, gbc);
        
        return panel;
    }
    
    private JPanel createWeatherPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), 
                "🌤️ Weather Conditions", 
                TitledBorder.LEFT, 
                TitledBorder.TOP));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        String[] weatherOptions = {"Sunny", "Partly Cloudy", "Overcast", "Light Rain", "Heavy Rain", "Snow", "Foggy", "Windy"};
        
        // Morning Weather
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Morning Conditions:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        weatherAMCombo = new JComboBox<>(weatherOptions);
        weatherAMCombo.setEditable(true);
        panel.add(weatherAMCombo, gbc);
        
        // Evening Weather
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        panel.add(new JLabel("Evening Conditions:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        weatherPMCombo = new JComboBox<>(weatherOptions);
        weatherPMCombo.setEditable(true);
        panel.add(weatherPMCombo, gbc);
        
        // High Temperature
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        panel.add(new JLabel("High Temperature (°F):"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        highTempSpinner = new JSpinner(new SpinnerNumberModel(70, -20, 120, 1));
        panel.add(highTempSpinner, gbc);
        
        // Low Temperature
        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        panel.add(new JLabel("Low Temperature (°F):"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        lowTempSpinner = new JSpinner(new SpinnerNumberModel(50, -20, 120, 1));
        panel.add(lowTempSpinner, gbc);
        
        return panel;
    }
    
    private JPanel createWorkPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), 
                "🔨 Work Description", 
                TitledBorder.LEFT, 
                TitledBorder.TOP));
        
        // Work Description
        JPanel workPanel = new JPanel(new BorderLayout());
        workPanel.add(new JLabel("Work Performed Today *:"), BorderLayout.NORTH);
        workDescriptionArea = new JTextArea(4, 40);
        workDescriptionArea.setLineWrap(true);
        workDescriptionArea.setWrapStyleWord(true);
        workDescriptionArea.setBorder(BorderFactory.createLoweredBevelBorder());
        workPanel.add(new JScrollPane(workDescriptionArea), BorderLayout.CENTER);
        
        panel.add(workPanel, BorderLayout.NORTH);
        
        // Notes
        JPanel notesPanel = new JPanel(new BorderLayout());
        notesPanel.setBorder(new EmptyBorder(10, 0, 0, 0));
        notesPanel.add(new JLabel("Additional Notes:"), BorderLayout.NORTH);
        notesArea = new JTextArea(3, 40);
        notesArea.setLineWrap(true);
        notesArea.setWrapStyleWord(true);
        notesArea.setBorder(BorderFactory.createLoweredBevelBorder());
        notesPanel.add(new JScrollPane(notesArea), BorderLayout.CENTER);
        
        panel.add(notesPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createSafetyPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), 
                "🦺 Safety Information", 
                TitledBorder.LEFT, 
                TitledBorder.TOP));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Safety Meeting
        gbc.gridx = 0; gbc.gridy = 0;
        safetyMeetingCheck = new JCheckBox("Safety meeting held today");
        panel.add(safetyMeetingCheck, gbc);
        
        // Incidents
        gbc.gridx = 0; gbc.gridy = 1;
        incidentsCheck = new JCheckBox("Incidents or near-misses occurred");
        panel.add(incidentsCheck, gbc);
        
        return panel;
    }
    
    private JPanel createSignaturePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), 
                "✍️ Digital Signature", 
                TitledBorder.LEFT, 
                TitledBorder.TOP));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Digital Signature *:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        signatureField = new JTextField(20);
        panel.add(signatureField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        JLabel signatureNote = new JLabel("<html><i>By entering your name, you digitally sign this report</i></html>");
        signatureNote.setFont(signatureNote.getFont().deriveFont(Font.ITALIC, 11f));
        signatureNote.setForeground(Color.GRAY);
        panel.add(signatureNote, gbc);
        
        return panel;
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        JButton createButton = new JButton("📝 Create Report");
        createButton.setFont(new Font("Arial", Font.BOLD, 14));
        createButton.setPreferredSize(new Dimension(150, 35));
        createButton.addActionListener(this::createReport);
        
        JButton clearButton = new JButton("🗑️ Clear Form");
        clearButton.setPreferredSize(new Dimension(150, 35));
        clearButton.addActionListener(this::clearForm);
        
        panel.add(createButton);
        panel.add(clearButton);
        
        return panel;
    }
    
    private void createReport(ActionEvent e) {
        try {
            // Validate required fields
            if (!validateForm()) {
                return;
            }
            
            // Create new field report
            FieldReport report = new FieldReport();
            
            // Set basic information
            report.setReporterName(reporterNameField.getText().trim());
            report.setLocation(locationField.getText().trim());
            report.setProjectName(projectNameField.getText().trim());
            report.setProjectNumber(projectNumberField.getText().trim());
            report.setDate(LocalDate.now());
            
            // Set weather information
            report.setWeatherConditionsAM((String) weatherAMCombo.getSelectedItem());
            report.setWeatherConditionsPM((String) weatherPMCombo.getSelectedItem());
            report.setHighTemperature((Integer) highTempSpinner.getValue());
            report.setLowTemperature((Integer) lowTempSpinner.getValue());
            
            // Set work information
            report.setWorkDescription(workDescriptionArea.getText().trim());
            report.setNotes(notesArea.getText().trim());
            
            // Set safety information
            report.setSafetyMeetingHeld(safetyMeetingCheck.isSelected());
            report.setIncidentsOccurred(incidentsCheck.isSelected());
            report.setDigitalSignature(signatureField.getText().trim());
            
            // Save report
            fieldReportService.createReport(report);
            
            // Show success message
            JOptionPane.showMessageDialog(
                this,
                "Field report created successfully!\n\nReport ID: " + report.getId(),
                "Report Created",
                JOptionPane.INFORMATION_MESSAGE
            );
            
            // Clear form
            clearForm(null);
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                this,
                "Error creating report: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    private void clearForm(ActionEvent e) {
        reporterNameField.setText("");
        locationField.setText("");
        projectNameField.setText("");
        projectNumberField.setText("");
        weatherAMCombo.setSelectedIndex(0);
        weatherPMCombo.setSelectedIndex(0);
        highTempSpinner.setValue(70);
        lowTempSpinner.setValue(50);
        workDescriptionArea.setText("");
        notesArea.setText("");
        safetyMeetingCheck.setSelected(false);
        incidentsCheck.setSelected(false);
        signatureField.setText("");
        
        // Focus on first field
        reporterNameField.requestFocus();
    }
    
    private boolean validateForm() {
        StringBuilder errors = new StringBuilder();
        
        if (reporterNameField.getText().trim().isEmpty()) {
            errors.append("• Reporter name is required\n");
        }
        
        if (locationField.getText().trim().isEmpty()) {
            errors.append("• Location is required\n");
        }
        
        if (projectNameField.getText().trim().isEmpty()) {
            errors.append("• Project name is required\n");
        }
        
        if (workDescriptionArea.getText().trim().isEmpty()) {
            errors.append("• Work description is required\n");
        }
        
        if (signatureField.getText().trim().isEmpty()) {
            errors.append("• Digital signature is required\n");
        }
        
        // Validate temperature range
        int highTemp = (Integer) highTempSpinner.getValue();
        int lowTemp = (Integer) lowTempSpinner.getValue();
        if (highTemp <= lowTemp) {
            errors.append("• High temperature must be greater than low temperature\n");
        }
        
        if (errors.length() > 0) {
            JOptionPane.showMessageDialog(
                this,
                "Please correct the following errors:\n\n" + errors.toString(),
                "Validation Error",
                JOptionPane.WARNING_MESSAGE
            );
            return false;
        }
        
        return true;
    }
}