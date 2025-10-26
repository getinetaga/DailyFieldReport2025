package com.fieldreport.gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * Main GUI Application for Daily Field Report Management System
 * 
 * This class provides a professional desktop interface for managing
 * field reports with modern Swing components and FlatLaf look and feel.
 * 
 * Features:
 * - Modern flat UI design
 * - Tabbed interface for different operations
 * - Professional form layouts
 * - Real-time validation
 * - Export capabilities
 * 
 * @author Daily Field Report Team
 * @version 1.0.0
 */
public class DailyFieldReportGUI extends JFrame {
    
    private static final String APP_TITLE = "Daily Field Report Management System v1.0";
    private static final String APP_ICON = "🏗️";
    
    // Services
    private final FieldReportService fieldReportService;
    private final ReportExportService exportService;
    
    // Main UI Components
    private JTabbedPane mainTabbedPane;
    private FieldReportFormPanel reportFormPanel;
    private ReportListPanel reportListPanel;
    private StatisticsPanel statisticsPanel;
    private ExportPanel exportPanel;
    
    /**
     * Initialize the GUI application
     */
    public DailyFieldReportGUI() {
        // Initialize services
        this.fieldReportService = new FieldReportService();
        this.exportService = new ReportExportService();
        
        // Initialize UI
        initializeUI();
        setupEventHandlers();
        
        // Center on screen
        setLocationRelativeTo(null);
        
        System.out.println("🏗️ Daily Field Report GUI Application initialized successfully!");
    }
    
    /**
     * Initialize the user interface components
     */
    private void initializeUI() {
        // Set up main frame
        setTitle(APP_TITLE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1200, 800));
        setPreferredSize(new Dimension(1400, 900));
        
        // Create main layout
        setLayout(new BorderLayout());
        
        // Create menu bar
        createMenuBar();
        
        // Create header panel
        add(createHeaderPanel(), BorderLayout.NORTH);
        
        // Create main tabbed pane
        createMainTabbedPane();
        add(mainTabbedPane, BorderLayout.CENTER);
        
        // Create status bar
        add(createStatusBar(), BorderLayout.SOUTH);
        
        // Pack and finalize
        pack();
    }
    
    /**
     * Create the application menu bar
     */
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        // File Menu
        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic('F');
        
        JMenuItem newReportItem = new JMenuItem("New Report");
        newReportItem.setAccelerator(KeyStroke.getKeyStroke("ctrl N"));
        newReportItem.addActionListener(e -> mainTabbedPane.setSelectedIndex(0));
        
        JMenuItem exportItem = new JMenuItem("Export Reports");
        exportItem.setAccelerator(KeyStroke.getKeyStroke("ctrl E"));
        exportItem.addActionListener(e -> mainTabbedPane.setSelectedIndex(3));
        
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.setAccelerator(KeyStroke.getKeyStroke("ctrl Q"));
        exitItem.addActionListener(e -> System.exit(0));
        
        fileMenu.add(newReportItem);
        fileMenu.addSeparator();
        fileMenu.add(exportItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        
        // View Menu
        JMenu viewMenu = new JMenu("View");
        viewMenu.setMnemonic('V');
        
        JMenuItem reportsItem = new JMenuItem("View Reports");
        reportsItem.setAccelerator(KeyStroke.getKeyStroke("ctrl R"));
        reportsItem.addActionListener(e -> mainTabbedPane.setSelectedIndex(1));
        
        JMenuItem statsItem = new JMenuItem("Statistics");
        statsItem.setAccelerator(KeyStroke.getKeyStroke("ctrl S"));
        statsItem.addActionListener(e -> mainTabbedPane.setSelectedIndex(2));
        
        viewMenu.add(reportsItem);
        viewMenu.add(statsItem);
        
        // Help Menu
        JMenu helpMenu = new JMenu("Help");
        helpMenu.setMnemonic('H');
        
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(this::showAboutDialog);
        
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(viewMenu);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    /**
     * Create the header panel with logo and title
     */
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));
        headerPanel.setBackground(new Color(0, 123, 255));
        
        // Title label
        JLabel titleLabel = new JLabel(APP_ICON + " " + APP_TITLE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        // Subtitle
        JLabel subtitleLabel = new JLabel("Professional Field Report Management for Construction & Operations");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(220, 220, 220));
        
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        titlePanel.add(titleLabel, BorderLayout.CENTER);
        titlePanel.add(subtitleLabel, BorderLayout.SOUTH);
        
        headerPanel.add(titlePanel, BorderLayout.WEST);
        
        return headerPanel;
    }
    
    /**
     * Create the main tabbed interface
     */
    private void createMainTabbedPane() {
        mainTabbedPane = new JTabbedPane(JTabbedPane.TOP);
        mainTabbedPane.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Create panels
        reportFormPanel = new FieldReportFormPanel(fieldReportService);
        reportListPanel = new ReportListPanel(fieldReportService);
        statisticsPanel = new StatisticsPanel(fieldReportService);
        exportPanel = new ExportPanel(fieldReportService, exportService);
        
        // Add tabs
        mainTabbedPane.addTab("📝 New Report", reportFormPanel);
        mainTabbedPane.addTab("📋 View Reports", reportListPanel);
        mainTabbedPane.addTab("📊 Statistics", statisticsPanel);
        mainTabbedPane.addTab("📥 Export", exportPanel);
        
        // Set tab change listener
        mainTabbedPane.addChangeListener(e -> {
            int selectedIndex = mainTabbedPane.getSelectedIndex();
            switch (selectedIndex) {
                case 1 -> reportListPanel.refreshReportList();
                case 2 -> statisticsPanel.updateStatistics();
                case 3 -> exportPanel.refreshData();
            }
        });
    }
    
    /**
     * Create the status bar
     */
    private JPanel createStatusBar() {
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBorder(BorderFactory.createEtchedBorder());
        statusBar.setPreferredSize(new Dimension(0, 25));
        
        JLabel statusLabel = new JLabel("Ready - " + LocalDate.now());
        statusLabel.setBorder(new EmptyBorder(2, 10, 2, 10));
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        
        statusBar.add(statusLabel, BorderLayout.WEST);
        
        return statusBar;
    }
    
    /**
     * Set up event handlers
     */
    private void setupEventHandlers() {
        // Window closing handler
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                int result = JOptionPane.showConfirmDialog(
                    DailyFieldReportGUI.this,
                    "Are you sure you want to exit the application?",
                    "Confirm Exit",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
                );
                
                if (result == JOptionPane.YES_OPTION) {
                    System.out.println("🏗️ Daily Field Report GUI Application closing...");
                    System.exit(0);
                }
            }
        });
    }
    
    /**
     * Show about dialog
     */
    private void showAboutDialog(ActionEvent e) {
        String message = """
            Daily Field Report Management System v1.0
            
            A professional desktop application for managing
            construction and field operation reports.
            
            Features:
            • Modern GUI with tabbed interface
            • Comprehensive field report forms
            • Export to PDF and text formats
            • Statistics and reporting
            • Professional validation
            
            Technology Stack:
            • Java 23 with Swing
            • FlatLaf Look and Feel
            • Maven Build System
            
            © 2025 Daily Field Report Team
            """;
        
        JOptionPane.showMessageDialog(
            this,
            message,
            "About Daily Field Report",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    /**
     * Main application entry point
     */
    public static void main(String[] args) {
        // Set system look and feel to FlatLaf
        try {
            FlatLightLaf.setup();
            
            // Enable anti-aliasing for better text rendering
            System.setProperty("awt.useSystemAAFontSettings", "on");
            System.setProperty("swing.aatext", "true");
            
        } catch (Exception e) {
            System.err.println("Failed to initialize FlatLaf look and feel: " + e.getMessage());
            // Fall back to system look and feel
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        
        // Create and show GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            System.out.println("🚀 Starting Daily Field Report GUI Application...");
            System.out.println("==================================================");
            
            try {
                DailyFieldReportGUI app = new DailyFieldReportGUI();
                app.setVisible(true);
                
                System.out.println("✅ Application started successfully!");
                System.out.println("📋 Ready to manage field reports");
                System.out.println("==================================================");
                
            } catch (Exception e) {
                System.err.println("❌ Failed to start application: " + e.getMessage());
                e.printStackTrace();
                
                JOptionPane.showMessageDialog(
                    null,
                    "Failed to start application: " + e.getMessage(),
                    "Application Error",
                    JOptionPane.ERROR_MESSAGE
                );
                
                System.exit(1);
            }
        });
    }
}