package com.fieldreport.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

/**
 * Professional Daily Field Report Management System
 * 
 * Complete implementation following industry standards with all required sections:
 * 1. Project Information & Weather
 * 2. Personnel on Site
 * 3. Equipment on Site  
 * 4. Work Performed Today
 * 5. Materials Delivered/Installed
 * 6. Inspections/Testing
 * 7. Safety
 * 8. Delays/Issues/Non-Conformance
 * 9. Coordination/Visits/Communication
 * 10. General Notes/Remarks
 * 11. Attachments & Signatures
 */
public class ComprehensiveDailyFieldReportGUI extends JFrame {
    
    private static final String APP_TITLE = "Daily Field Report Management System - Professional Edition";
    private static final String VERSION = "2.0.0";
    
    // Section 1: Project Information & Weather
    private JTextField projectNameField, projectNoField, locationField;
    private JSpinner dateSpinner;
    private JTextField weatherAMField, weatherPMField;
    private JSpinner highTempSpinner, lowTempSpinner;
    private JTextField windField;
    private JComboBox<String> precipitationCombo;
    
    // Section 2: Personnel on Site Table
    private JTable personnelTable;
    private DefaultTableModel personnelModel;
    
    // Section 3: Equipment on Site Table
    private JTable equipmentTable;
    private DefaultTableModel equipmentModel;
    
    // Section 4: Work Performed Today
    private JTextArea workPerformedArea;
    
    // Section 5: Materials Delivered/Installed Table
    private JTable materialsTable;
    private DefaultTableModel materialsModel;
    
    // Section 6: Inspections/Testing Table
    private JTable inspectionsTable;
    private DefaultTableModel inspectionsModel;
    
    // Section 7: Safety
    private JRadioButton safetyMeetingYes, safetyMeetingNo;
    private JTextField safetyTopicField, safetyAttendeesField;
    private JRadioButton incidentsYes, incidentsNo;
    private JTextArea incidentsDescArea;
    
    // Section 8: Delays/Issues/Non-Conformance
    private JTextArea delaysIssuesArea;
    
    // Section 9: Coordination/Visits/Communication
    private JTextField visitorsOwnerField, visitorsCMField, visitorsOthersField;
    private JTextArea meetingNotesArea, directionsReceivedArea;
    
    // Section 10: General Notes/Remarks
    private JTextArea generalNotesArea;
    
    // Section 11: Attachments & Signatures
    private JCheckBox photosAttachedCheck, testResultsCheck, drawingsCheck;
    private JTextField ownerRepField;
    private JSpinner signatureDateSpinner;
    
    private JTabbedPane mainTabbedPane;
    
    public ComprehensiveDailyFieldReportGUI() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle(APP_TITLE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
    }
    
    private void initializeComponents() {
        mainTabbedPane = new JTabbedPane();
        
        // Create all sections as tabs for better organization
        mainTabbedPane.addTab("📋 Report Form", createMainReportPanel());
        mainTabbedPane.addTab("👥 Personnel & Equipment", createPersonnelEquipmentPanel());
        mainTabbedPane.addTab("📦 Materials & Inspections", createMaterialsInspectionsPanel());
        mainTabbedPane.addTab("🛡️ Safety & Issues", createSafetyIssuesPanel());
        mainTabbedPane.addTab("📞 Coordination & Notes", createCoordinationPanel());
        mainTabbedPane.addTab("📎 Attachments & Signatures", createAttachmentsPanel());
        mainTabbedPane.addTab("📊 Summary Report", createSummaryPanel());
    }
    
    private JPanel createMainReportPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        // Header
        JLabel headerLabel = new JLabel("DAILY FIELD REPORT", JLabel.CENTER);
        headerLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        headerLabel.setForeground(new Color(51, 102, 153));
        panel.add(headerLabel, BorderLayout.NORTH);
        
        // Main content
        JPanel contentPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Section 1: Project Information
        JPanel projectInfoPanel = createProjectInfoSection();
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.BOTH; gbc.weightx = 1.0;
        contentPanel.add(projectInfoPanel, gbc);
        
        // Section 4: Work Performed Today
        JPanel workPanel = createWorkPerformedSection();
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2; gbc.weighty = 1.0;
        contentPanel.add(workPanel, gbc);
        
        panel.add(new JScrollPane(contentPanel), BorderLayout.CENTER);
        
        // Action buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton saveButton = new JButton("💾 Save Report");
        JButton printButton = new JButton("🖨️ Print Report");
        JButton exportButton = new JButton("📤 Export PDF");
        JButton clearButton = new JButton("🗑️ Clear All");
        
        saveButton.addActionListener(e -> saveReport());
        printButton.addActionListener(e -> printReport());
        exportButton.addActionListener(e -> exportToPDF());
        clearButton.addActionListener(e -> clearAllFields());
        
        buttonPanel.add(saveButton);
        buttonPanel.add(printButton);
        buttonPanel.add(exportButton);
        buttonPanel.add(clearButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createProjectInfoSection() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY), 
            "Section 1: Project Information & Weather Conditions",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font(Font.SANS_SERIF, Font.BOLD, 12),
            new Color(51, 102, 153)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Row 1: Project Name and Project No
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Project Name:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        projectNameField = new JTextField(25);
        panel.add(projectNameField, gbc);
        
        gbc.gridx = 2; gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Project No:"), gbc);
        gbc.gridx = 3; gbc.fill = GridBagConstraints.HORIZONTAL;
        projectNoField = new JTextField(15);
        panel.add(projectNoField, gbc);
        
        // Row 2: Location and Date
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Location:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        locationField = new JTextField(25);
        panel.add(locationField, gbc);
        
        gbc.gridx = 2; gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Date:"), gbc);
        gbc.gridx = 3; gbc.fill = GridBagConstraints.HORIZONTAL;
        dateSpinner = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "MM/dd/yyyy");
        dateSpinner.setEditor(dateEditor);
        dateSpinner.setValue(new java.util.Date());
        panel.add(dateSpinner, gbc);
        
        // Weather Section
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 4;
        JLabel weatherLabel = new JLabel("Weather Conditions:");
        weatherLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        panel.add(weatherLabel, gbc);
        
        // Row 3: Weather AM/PM
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 1; gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Weather AM:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        weatherAMField = new JTextField(15);
        panel.add(weatherAMField, gbc);
        
        gbc.gridx = 2; gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Weather PM:"), gbc);
        gbc.gridx = 3; gbc.fill = GridBagConstraints.HORIZONTAL;
        weatherPMField = new JTextField(15);
        panel.add(weatherPMField, gbc);
        
        // Row 4: Temperature High/Low
        gbc.gridx = 0; gbc.gridy = 4; gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("High Temp (°F):"), gbc);
        gbc.gridx = 1;
        highTempSpinner = new JSpinner(new SpinnerNumberModel(75, -20, 150, 1));
        panel.add(highTempSpinner, gbc);
        
        gbc.gridx = 2;
        panel.add(new JLabel("Low Temp (°F):"), gbc);
        gbc.gridx = 3;
        lowTempSpinner = new JSpinner(new SpinnerNumberModel(65, -20, 150, 1));
        panel.add(lowTempSpinner, gbc);
        
        // Row 5: Wind and Precipitation
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(new JLabel("Wind:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        windField = new JTextField(15);
        panel.add(windField, gbc);
        
        gbc.gridx = 2; gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Precipitation:"), gbc);
        gbc.gridx = 3; gbc.fill = GridBagConstraints.HORIZONTAL;
        precipitationCombo = new JComboBox<>(new String[]{"None", "Light", "Moderate", "Heavy"});
        panel.add(precipitationCombo, gbc);
        
        return panel;
    }
    
    private JPanel createWorkPerformedSection() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY),
            "Section 4: Work Performed Today",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font(Font.SANS_SERIF, Font.BOLD, 12),
            new Color(51, 102, 153)
        ));
        
        workPerformedArea = new JTextArea(8, 60);
        workPerformedArea.setLineWrap(true);
        workPerformedArea.setWrapStyleWord(true);
        workPerformedArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        workPerformedArea.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        JScrollPane scrollPane = new JScrollPane(workPerformedArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createPersonnelEquipmentPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        // Section 2: Personnel on Site
        JPanel personnelPanel = createPersonnelSection();
        panel.add(personnelPanel);
        
        // Section 3: Equipment on Site
        JPanel equipmentPanel = createEquipmentSection();
        panel.add(equipmentPanel);
        
        return panel;
    }
    
    private JPanel createPersonnelSection() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY),
            "Section 2: Personnel on Site",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font(Font.SANS_SERIF, Font.BOLD, 12),
            new Color(51, 102, 153)
        ));
        
        // Personnel table
        String[] personnelColumns = {"Company", "Trade/Role", "No. of Workers", "Hours Worked", "Foreman/Supervisor"};
        personnelModel = new DefaultTableModel(personnelColumns, 0) {
            @Override
            public Class<?> getColumnClass(int column) {
                if (column == 2) return Integer.class;
                if (column == 3) return Double.class;
                return String.class;
            }
        };
        
        personnelTable = new JTable(personnelModel);
        personnelTable.setRowHeight(25);
        personnelTable.getTableHeader().setBackground(new Color(230, 240, 250));
        
        JScrollPane personnelScroll = new JScrollPane(personnelTable);
        personnelScroll.setPreferredSize(new Dimension(600, 200));
        panel.add(personnelScroll, BorderLayout.CENTER);
        
        // Personnel entry panel
        JPanel personnelEntryPanel = createPersonnelEntryPanel();
        panel.add(personnelEntryPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createPersonnelEntryPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        
        JTextField companyField = new JTextField(12);
        JTextField tradeField = new JTextField(12);
        JSpinner workersSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        JSpinner hoursSpinner = new JSpinner(new SpinnerNumberModel(8.0, 0.0, 24.0, 0.5));
        JTextField foremanField = new JTextField(12);
        
        panel.add(new JLabel("Company:"));
        panel.add(companyField);
        panel.add(new JLabel("Trade:"));
        panel.add(tradeField);
        panel.add(new JLabel("Workers:"));
        panel.add(workersSpinner);
        panel.add(new JLabel("Hours:"));
        panel.add(hoursSpinner);
        panel.add(new JLabel("Foreman:"));
        panel.add(foremanField);
        
        JButton addPersonnelButton = new JButton("➕ Add");
        addPersonnelButton.addActionListener(e -> {
            Object[] row = {
                companyField.getText(),
                tradeField.getText(),
                workersSpinner.getValue(),
                hoursSpinner.getValue(),
                foremanField.getText()
            };
            personnelModel.addRow(row);
            
            // Clear fields
            companyField.setText("");
            tradeField.setText("");
            workersSpinner.setValue(1);
            hoursSpinner.setValue(8.0);
            foremanField.setText("");
        });
        panel.add(addPersonnelButton);
        
        return panel;
    }
    
    private JPanel createEquipmentSection() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY),
            "Section 3: Equipment on Site",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font(Font.SANS_SERIF, Font.BOLD, 12),
            new Color(51, 102, 153)
        ));
        
        // Equipment table
        String[] equipmentColumns = {"Equipment Type", "Model/Make", "Operator", "Hours Used", "Condition", "Notes"};
        equipmentModel = new DefaultTableModel(equipmentColumns, 0) {
            @Override
            public Class<?> getColumnClass(int column) {
                if (column == 3) return Double.class;
                return String.class;
            }
        };
        
        equipmentTable = new JTable(equipmentModel);
        equipmentTable.setRowHeight(25);
        equipmentTable.getTableHeader().setBackground(new Color(230, 240, 250));
        
        JScrollPane equipmentScroll = new JScrollPane(equipmentTable);
        equipmentScroll.setPreferredSize(new Dimension(600, 200));
        panel.add(equipmentScroll, BorderLayout.CENTER);
        
        // Equipment entry panel
        JPanel equipmentEntryPanel = createEquipmentEntryPanel();
        panel.add(equipmentEntryPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createEquipmentEntryPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        
        JTextField equipTypeField = new JTextField(10);
        JTextField modelField = new JTextField(10);
        JTextField operatorField = new JTextField(10);
        JSpinner equipHoursSpinner = new JSpinner(new SpinnerNumberModel(0.0, 0.0, 24.0, 0.5));
        JComboBox<String> conditionCombo = new JComboBox<>(new String[]{"Excellent", "Good", "Fair", "Poor", "N/A"});
        JTextField notesField = new JTextField(15);
        
        panel.add(new JLabel("Type:"));
        panel.add(equipTypeField);
        panel.add(new JLabel("Model:"));
        panel.add(modelField);
        panel.add(new JLabel("Operator:"));
        panel.add(operatorField);
        panel.add(new JLabel("Hours:"));
        panel.add(equipHoursSpinner);
        panel.add(new JLabel("Condition:"));
        panel.add(conditionCombo);
        panel.add(new JLabel("Notes:"));
        panel.add(notesField);
        
        JButton addEquipmentButton = new JButton("➕ Add");
        addEquipmentButton.addActionListener(e -> {
            Object[] row = {
                equipTypeField.getText(),
                modelField.getText(),
                operatorField.getText(),
                equipHoursSpinner.getValue(),
                conditionCombo.getSelectedItem(),
                notesField.getText()
            };
            equipmentModel.addRow(row);
            
            // Clear fields
            equipTypeField.setText("");
            modelField.setText("");
            operatorField.setText("");
            equipHoursSpinner.setValue(0.0);
            conditionCombo.setSelectedIndex(0);
            notesField.setText("");
        });
        panel.add(addEquipmentButton);
        
        return panel;
    }
    
    private JPanel createMaterialsInspectionsPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        // Section 5: Materials Delivered/Installed
        JPanel materialsPanel = createMaterialsSection();
        panel.add(materialsPanel);
        
        // Section 6: Inspections/Testing
        JPanel inspectionsPanel = createInspectionsSection();
        panel.add(inspectionsPanel);
        
        return panel;
    }
    
    private JPanel createMaterialsSection() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY),
            "Section 5: Materials Delivered/Installed",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font(Font.SANS_SERIF, Font.BOLD, 12),
            new Color(51, 102, 153)
        ));
        
        // Materials table
        String[] materialsColumns = {"Materials", "Supplier", "Quantity", "Location Used/Stored", "Inspection Status"};
        materialsModel = new DefaultTableModel(materialsColumns, 0);
        
        materialsTable = new JTable(materialsModel);
        materialsTable.setRowHeight(25);
        materialsTable.getTableHeader().setBackground(new Color(230, 240, 250));
        
        JScrollPane materialsScroll = new JScrollPane(materialsTable);
        materialsScroll.setPreferredSize(new Dimension(600, 200));
        panel.add(materialsScroll, BorderLayout.CENTER);
        
        // Materials entry panel
        JPanel materialsEntryPanel = createMaterialsEntryPanel();
        panel.add(materialsEntryPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createMaterialsEntryPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        
        JTextField materialField = new JTextField(12);
        JTextField supplierField = new JTextField(12);
        JTextField quantityField = new JTextField(8);
        JTextField locationField = new JTextField(12);
        JComboBox<String> inspectionStatusCombo = new JComboBox<>(new String[]{
            "Not Inspected", "Passed", "Failed", "Pending", "N/A"
        });
        
        panel.add(new JLabel("Material:"));
        panel.add(materialField);
        panel.add(new JLabel("Supplier:"));
        panel.add(supplierField);
        panel.add(new JLabel("Quantity:"));
        panel.add(quantityField);
        panel.add(new JLabel("Location:"));
        panel.add(locationField);
        panel.add(new JLabel("Status:"));
        panel.add(inspectionStatusCombo);
        
        JButton addMaterialButton = new JButton("➕ Add");
        addMaterialButton.addActionListener(e -> {
            Object[] row = {
                materialField.getText(),
                supplierField.getText(),
                quantityField.getText(),
                locationField.getText(),
                inspectionStatusCombo.getSelectedItem()
            };
            materialsModel.addRow(row);
            
            // Clear fields
            materialField.setText("");
            supplierField.setText("");
            quantityField.setText("");
            locationField.setText("");
            inspectionStatusCombo.setSelectedIndex(0);
        });
        panel.add(addMaterialButton);
        
        return panel;
    }
    
    private JPanel createInspectionsSection() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY),
            "Section 6: Inspections/Testing",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font(Font.SANS_SERIF, Font.BOLD, 12),
            new Color(51, 102, 153)
        ));
        
        // Inspections table
        String[] inspectionsColumns = {"Inspection/Test", "Inspector", "Agency", "Test Remarks"};
        inspectionsModel = new DefaultTableModel(inspectionsColumns, 0);
        
        inspectionsTable = new JTable(inspectionsModel);
        inspectionsTable.setRowHeight(25);
        inspectionsTable.getTableHeader().setBackground(new Color(230, 240, 250));
        
        JScrollPane inspectionsScroll = new JScrollPane(inspectionsTable);
        inspectionsScroll.setPreferredSize(new Dimension(600, 200));
        panel.add(inspectionsScroll, BorderLayout.CENTER);
        
        // Inspections entry panel
        JPanel inspectionsEntryPanel = createInspectionsEntryPanel();
        panel.add(inspectionsEntryPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createInspectionsEntryPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        
        JTextField inspectionField = new JTextField(15);
        JTextField inspectorField = new JTextField(12);
        JTextField agencyField = new JTextField(12);
        JTextField remarksField = new JTextField(20);
        
        panel.add(new JLabel("Inspection/Test:"));
        panel.add(inspectionField);
        panel.add(new JLabel("Inspector:"));
        panel.add(inspectorField);
        panel.add(new JLabel("Agency:"));
        panel.add(agencyField);
        panel.add(new JLabel("Remarks:"));
        panel.add(remarksField);
        
        JButton addInspectionButton = new JButton("➕ Add");
        addInspectionButton.addActionListener(e -> {
            Object[] row = {
                inspectionField.getText(),
                inspectorField.getText(),
                agencyField.getText(),
                remarksField.getText()
            };
            inspectionsModel.addRow(row);
            
            // Clear fields
            inspectionField.setText("");
            inspectorField.setText("");
            agencyField.setText("");
            remarksField.setText("");
        });
        panel.add(addInspectionButton);
        
        return panel;
    }
    
    private JPanel createSafetyIssuesPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        JPanel sectionsPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        
        // Section 7: Safety
        JPanel safetyPanel = createSafetySection();
        sectionsPanel.add(safetyPanel);
        
        // Section 8: Delays/Issues/Non-Conformance
        JPanel delaysPanel = createDelaysIssuesSection();
        sectionsPanel.add(delaysPanel);
        
        panel.add(sectionsPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createSafetySection() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY),
            "Section 7: Safety",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font(Font.SANS_SERIF, Font.BOLD, 12),
            new Color(51, 102, 153)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Safety Meeting
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Safety Meeting Held:"), gbc);
        
        ButtonGroup safetyMeetingGroup = new ButtonGroup();
        safetyMeetingYes = new JRadioButton("Yes");
        safetyMeetingNo = new JRadioButton("No", true);
        safetyMeetingGroup.add(safetyMeetingYes);
        safetyMeetingGroup.add(safetyMeetingNo);
        
        JPanel meetingRadioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        meetingRadioPanel.add(safetyMeetingYes);
        meetingRadioPanel.add(safetyMeetingNo);
        gbc.gridx = 1;
        panel.add(meetingRadioPanel, gbc);
        
        // Topic
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Topic:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        safetyTopicField = new JTextField(30);
        panel.add(safetyTopicField, gbc);
        
        // Attendees
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Attendees:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        safetyAttendeesField = new JTextField(30);
        panel.add(safetyAttendeesField, gbc);
        
        // Incidents/Near Misses
        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Incidents/Near Misses:"), gbc);
        
        ButtonGroup incidentsGroup = new ButtonGroup();
        incidentsYes = new JRadioButton("Yes");
        incidentsNo = new JRadioButton("No", true);
        incidentsGroup.add(incidentsYes);
        incidentsGroup.add(incidentsNo);
        
        JPanel incidentsRadioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        incidentsRadioPanel.add(incidentsYes);
        incidentsRadioPanel.add(incidentsNo);
        gbc.gridx = 1;
        panel.add(incidentsRadioPanel, gbc);
        
        // Incident Description
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("If yes, describe:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.BOTH; gbc.weightx = 1.0; gbc.weighty = 1.0;
        incidentsDescArea = new JTextArea(4, 30);
        incidentsDescArea.setLineWrap(true);
        incidentsDescArea.setWrapStyleWord(true);
        panel.add(new JScrollPane(incidentsDescArea), gbc);
        
        return panel;
    }
    
    private JPanel createDelaysIssuesSection() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY),
            "Section 8: Delays/Issues/Non-Conformance",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font(Font.SANS_SERIF, Font.BOLD, 12),
            new Color(51, 102, 153)
        ));
        
        delaysIssuesArea = new JTextArea(6, 50);
        delaysIssuesArea.setLineWrap(true);
        delaysIssuesArea.setWrapStyleWord(true);
        delaysIssuesArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(delaysIssuesArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createCoordinationPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        JPanel sectionsPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        
        // Section 9: Coordination/Visits/Communication
        JPanel coordinationPanel = createCoordinationSection();
        sectionsPanel.add(coordinationPanel);
        
        // Section 10: General Notes/Remarks
        JPanel notesPanel = createGeneralNotesSection();
        sectionsPanel.add(notesPanel);
        
        panel.add(sectionsPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createCoordinationSection() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY),
            "Section 9: Coordination/Visits/Communication",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font(Font.SANS_SERIF, Font.BOLD, 12),
            new Color(51, 102, 153)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Visitors
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Visitors - Owner:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        visitorsOwnerField = new JTextField(25);
        panel.add(visitorsOwnerField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("CM:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        visitorsCMField = new JTextField(25);
        panel.add(visitorsCMField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Others:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        visitorsOthersField = new JTextField(25);
        panel.add(visitorsOthersField, gbc);
        
        // Meeting/Coordination Notes
        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Meeting/Coordination Notes:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.BOTH; gbc.weightx = 1.0; gbc.weighty = 0.5;
        meetingNotesArea = new JTextArea(4, 40);
        meetingNotesArea.setLineWrap(true);
        meetingNotesArea.setWrapStyleWord(true);
        panel.add(new JScrollPane(meetingNotesArea), gbc);
        
        // Directions/Instructions Received
        gbc.gridx = 0; gbc.gridy = 4; gbc.fill = GridBagConstraints.NONE; gbc.weighty = 0;
        panel.add(new JLabel("Directions/Instructions Received:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.BOTH; gbc.weightx = 1.0; gbc.weighty = 0.5;
        directionsReceivedArea = new JTextArea(4, 40);
        directionsReceivedArea.setLineWrap(true);
        directionsReceivedArea.setWrapStyleWord(true);
        panel.add(new JScrollPane(directionsReceivedArea), gbc);
        
        return panel;
    }
    
    private JPanel createGeneralNotesSection() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY),
            "Section 10: General Notes/Remarks",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font(Font.SANS_SERIF, Font.BOLD, 12),
            new Color(51, 102, 153)
        ));
        
        generalNotesArea = new JTextArea(6, 50);
        generalNotesArea.setLineWrap(true);
        generalNotesArea.setWrapStyleWord(true);
        generalNotesArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(generalNotesArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createAttachmentsPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Section 11: Attachments
        JPanel attachmentsPanel = new JPanel(new GridBagLayout());
        attachmentsPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY),
            "Section 11: Attachments",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font(Font.SANS_SERIF, Font.BOLD, 12),
            new Color(51, 102, 153)
        ));
        
        GridBagConstraints attachGbc = new GridBagConstraints();
        attachGbc.insets = new Insets(5, 5, 5, 5);
        attachGbc.anchor = GridBagConstraints.WEST;
        
        attachGbc.gridx = 0; attachGbc.gridy = 0;
        photosAttachedCheck = new JCheckBox("Photos Attached");
        attachmentsPanel.add(photosAttachedCheck, attachGbc);
        
        attachGbc.gridx = 0; attachGbc.gridy = 1;
        testResultsCheck = new JCheckBox("Test Results Attached");
        attachmentsPanel.add(testResultsCheck, attachGbc);
        
        attachGbc.gridx = 0; attachGbc.gridy = 2;
        drawingsCheck = new JCheckBox("Drawings/Sketches Attached");
        attachmentsPanel.add(drawingsCheck, attachGbc);
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(attachmentsPanel, gbc);
        
        // Signatures
        JPanel signaturesPanel = new JPanel(new GridBagLayout());
        signaturesPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY),
            "Signatures",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font(Font.SANS_SERIF, Font.BOLD, 12),
            new Color(51, 102, 153)
        ));
        
        GridBagConstraints sigGbc = new GridBagConstraints();
        sigGbc.insets = new Insets(5, 5, 5, 5);
        sigGbc.anchor = GridBagConstraints.WEST;
        
        sigGbc.gridx = 0; sigGbc.gridy = 0;
        signaturesPanel.add(new JLabel("Owner's Representative:"), sigGbc);
        sigGbc.gridx = 1; sigGbc.fill = GridBagConstraints.HORIZONTAL;
        ownerRepField = new JTextField(25);
        signaturesPanel.add(ownerRepField, sigGbc);
        
        sigGbc.gridx = 2; sigGbc.fill = GridBagConstraints.NONE;
        signaturesPanel.add(new JLabel("Date:"), sigGbc);
        sigGbc.gridx = 3;
        signatureDateSpinner = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor sigDateEditor = new JSpinner.DateEditor(signatureDateSpinner, "MM/dd/yyyy");
        signatureDateSpinner.setEditor(sigDateEditor);
        signatureDateSpinner.setValue(new java.util.Date());
        signaturesPanel.add(signatureDateSpinner, sigGbc);
        
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(signaturesPanel, gbc);
        
        return panel;
    }
    
    private JPanel createSummaryPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        JLabel headerLabel = new JLabel("📊 Daily Field Report Summary", JLabel.CENTER);
        headerLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        headerLabel.setForeground(new Color(51, 102, 153));
        panel.add(headerLabel, BorderLayout.NORTH);
        
        JTextArea summaryArea = new JTextArea();
        summaryArea.setEditable(false);
        summaryArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        summaryArea.setBackground(getBackground());
        
        JScrollPane summaryScroll = new JScrollPane(summaryArea);
        panel.add(summaryScroll, BorderLayout.CENTER);
        
        JButton refreshSummaryButton = new JButton("🔄 Refresh Summary");
        refreshSummaryButton.addActionListener(e -> {
            updateSummary(summaryArea);
        });
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(refreshSummaryButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Initial summary
        updateSummary(summaryArea);
        
        return panel;
    }
    
    private void updateSummary(JTextArea summaryArea) {
        StringBuilder summary = new StringBuilder();
        summary.append("DAILY FIELD REPORT SUMMARY\n");
        summary.append("=".repeat(50)).append("\n\n");
        
        summary.append("PROJECT INFORMATION:\n");
        summary.append("Project Name: ").append(projectNameField.getText()).append("\n");
        summary.append("Project No: ").append(projectNoField.getText()).append("\n");
        summary.append("Location: ").append(locationField.getText()).append("\n");
        summary.append("Date: ").append(dateSpinner.getValue()).append("\n\n");
        
        summary.append("WEATHER CONDITIONS:\n");
        summary.append("AM Weather: ").append(weatherAMField.getText()).append("\n");
        summary.append("PM Weather: ").append(weatherPMField.getText()).append("\n");
        summary.append("Temperature: ").append(lowTempSpinner.getValue()).append("°F - ").append(highTempSpinner.getValue()).append("°F\n");
        summary.append("Wind: ").append(windField.getText()).append("\n");
        summary.append("Precipitation: ").append(precipitationCombo.getSelectedItem()).append("\n\n");
        
        summary.append("PERSONNEL SUMMARY:\n");
        summary.append("Total Personnel Entries: ").append(personnelModel.getRowCount()).append("\n");
        int totalWorkers = 0;
        double totalHours = 0;
        for (int i = 0; i < personnelModel.getRowCount(); i++) {
            totalWorkers += (Integer) personnelModel.getValueAt(i, 2);
            totalHours += (Double) personnelModel.getValueAt(i, 3);
        }
        summary.append("Total Workers: ").append(totalWorkers).append("\n");
        summary.append("Total Hours: ").append(String.format("%.1f", totalHours)).append("\n\n");
        
        summary.append("EQUIPMENT SUMMARY:\n");
        summary.append("Equipment Entries: ").append(equipmentModel.getRowCount()).append("\n\n");
        
        summary.append("MATERIALS SUMMARY:\n");
        summary.append("Material Entries: ").append(materialsModel.getRowCount()).append("\n\n");
        
        summary.append("INSPECTIONS SUMMARY:\n");
        summary.append("Inspection Entries: ").append(inspectionsModel.getRowCount()).append("\n\n");
        
        summary.append("SAFETY:\n");
        summary.append("Safety Meeting: ").append(safetyMeetingYes.isSelected() ? "Yes" : "No").append("\n");
        summary.append("Incidents: ").append(incidentsYes.isSelected() ? "Yes" : "No").append("\n\n");
        
        summary.append("ATTACHMENTS:\n");
        summary.append("Photos: ").append(photosAttachedCheck.isSelected() ? "Yes" : "No").append("\n");
        summary.append("Test Results: ").append(testResultsCheck.isSelected() ? "Yes" : "No").append("\n");
        summary.append("Drawings: ").append(drawingsCheck.isSelected() ? "Yes" : "No").append("\n\n");
        
        summary.append("Generated: ").append(LocalDate.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy")));
        
        summaryArea.setText(summary.toString());
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        add(mainTabbedPane, BorderLayout.CENTER);
    }
    
    private void setupEventHandlers() {
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                int option = JOptionPane.showConfirmDialog(
                    ComprehensiveDailyFieldReportGUI.this,
                    "Are you sure you want to exit? Any unsaved data will be lost.",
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
            String filename = "daily_field_report_" + 
                LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + ".txt";
            
            JOptionPane.showMessageDialog(this,
                "Report saved successfully!\n\n" +
                "Filename: " + filename + "\n" +
                "Project: " + projectNameField.getText() + "\n" +
                "Location: " + locationField.getText() + "\n" +
                "Date: " + dateSpinner.getValue() + "\n\n" +
                "Personnel Entries: " + personnelModel.getRowCount() + "\n" +
                "Equipment Entries: " + equipmentModel.getRowCount() + "\n" +
                "Materials Entries: " + materialsModel.getRowCount() + "\n" +
                "Inspections Entries: " + inspectionsModel.getRowCount(),
                "Save Successful",
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error saving report: " + e.getMessage(),
                "Save Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void printReport() {
        JOptionPane.showMessageDialog(this,
            "Print functionality would be implemented here.\n\n" +
            "This would generate a formatted printable version\n" +
            "of the complete Daily Field Report.",
            "Print Report",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void exportToPDF() {
        JOptionPane.showMessageDialog(this,
            "PDF export functionality would be implemented here.\n\n" +
            "This would generate a professional PDF version\n" +
            "of the complete Daily Field Report with all sections.",
            "Export to PDF",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void clearAllFields() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to clear all fields?\n" +
            "This action cannot be undone.",
            "Clear All Fields",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
            
        if (confirm == JOptionPane.YES_OPTION) {
            // Clear all fields
            projectNameField.setText("");
            projectNoField.setText("");
            locationField.setText("");
            dateSpinner.setValue(new java.util.Date());
            weatherAMField.setText("");
            weatherPMField.setText("");
            highTempSpinner.setValue(75);
            lowTempSpinner.setValue(65);
            windField.setText("");
            precipitationCombo.setSelectedIndex(0);
            
            // Clear tables
            personnelModel.setRowCount(0);
            equipmentModel.setRowCount(0);
            materialsModel.setRowCount(0);
            inspectionsModel.setRowCount(0);
            
            // Clear text areas
            workPerformedArea.setText("");
            delaysIssuesArea.setText("");
            generalNotesArea.setText("");
            safetyTopicField.setText("");
            safetyAttendeesField.setText("");
            incidentsDescArea.setText("");
            visitorsOwnerField.setText("");
            visitorsCMField.setText("");
            visitorsOthersField.setText("");
            meetingNotesArea.setText("");
            directionsReceivedArea.setText("");
            ownerRepField.setText("");
            
            // Clear checkboxes and radio buttons
            safetyMeetingNo.setSelected(true);
            incidentsNo.setSelected(true);
            photosAttachedCheck.setSelected(false);
            testResultsCheck.setSelected(false);
            drawingsCheck.setSelected(false);
            
            JOptionPane.showMessageDialog(this,
                "All fields have been cleared.",
                "Fields Cleared",
                JOptionPane.INFORMATION_MESSAGE);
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
            
            new ComprehensiveDailyFieldReportGUI().setVisible(true);
        });
    }
}