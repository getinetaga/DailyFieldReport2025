package com.fieldreport.gui;

import com.fieldreport.model.FieldReport;
import com.fieldreport.service.FieldReportService;
import com.fieldreport.service.ReportExportService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;

/**
 * Simplified Main GUI Application for Daily Field Report Management System
 * 
 * This is a simplified version that compiles without external dependencies
 */
public class SimpleDailyFieldReportGUI extends JFrame {
    
    private static final String APP_TITLE = "Daily Field Report Management System v1.0";
    private static final String APP_ICON = "🏗️";
    
    // Services
    private final FieldReportService fieldReportService;
    private final ReportExportService exportService;
    
    // Main UI Components
    private JTabbedPane mainTabbedPane;
    
    /**
     * Initialize the GUI application
     */
    public SimpleDailyFieldReportGUI() {
        // Initialize services
        this.fieldReportService = new FieldReportService();
        this.exportService = new ReportExportService();
        
        // Initialize UI
        initializeUI();
        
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
        setMinimumSize(new Dimension(1000, 700));
        setPreferredSize(new Dimension(1200, 800));
        
        // Create main layout
        setLayout(new BorderLayout());
        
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
        
        // Create simple welcome panel
        JPanel welcomePanel = createWelcomePanel();
        
        // Add tabs
        mainTabbedPane.addTab("📝 Welcome", welcomePanel);
        mainTabbedPane.addTab("📋 Reports", createSimpleReportsPanel());
        mainTabbedPane.addTab("📊 Statistics", createSimpleStatsPanel());
    }
    
    /**
     * Create welcome panel
     */
    private JPanel createWelcomePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(40, 40, 40, 40));
        
        JTextArea welcomeText = new JTextArea();
        welcomeText.setEditable(false);
        welcomeText.setFont(new Font("Arial", Font.PLAIN, 16));
        welcomeText.setText("""
            Welcome to Daily Field Report Management System!
            
            This is a professional desktop application for managing
            construction and field operation reports.
            
            Features:
            • Create comprehensive field reports
            • Track personnel and equipment
            • Export to multiple formats
            • Professional validation and safety tracking
            
            Getting Started:
            1. Click on the Reports tab to view existing reports
            2. Use the Statistics tab to see report analytics
            3. All data is automatically saved
            
            The application includes sample data to demonstrate functionality.
            """);
        
        panel.add(new JScrollPane(welcomeText), BorderLayout.CENTER);
        
        // Add action buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton viewReportsBtn = new JButton("📋 View Reports");
        JButton aboutBtn = new JButton("ℹ️ About");
        
        aboutBtn.addActionListener(this::showAboutDialog);
        
        buttonPanel.add(viewReportsBtn);
        buttonPanel.add(aboutBtn);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    /**
     * Create simple reports panel
     */
    private JPanel createSimpleReportsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("📋 Field Reports");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBorder(new EmptyBorder(0, 0, 15, 0));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Create a simple list of reports
        DefaultListModel<String> listModel = new DefaultListModel<>();
        listModel.addElement("2025-10-25 - City Center Plaza - John Smith");
        listModel.addElement("2025-10-24 - I-95 Bridge Replacement - Maria Rodriguez");
        listModel.addElement("Sample reports are available for demonstration");
        
        JList<String> reportsList = new JList<>(listModel);
        reportsList.setFont(new Font("Arial", Font.PLAIN, 14));
        
        JScrollPane scrollPane = new JScrollPane(reportsList);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Create simple statistics panel
     */
    private JPanel createSimpleStatsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("📊 Report Statistics");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBorder(new EmptyBorder(0, 0, 20, 0));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Create stats grid
        JPanel statsGrid = new JPanel(new GridLayout(2, 2, 20, 20));
        
        statsGrid.add(createStatCard("📋 Total Reports", "2", Color.BLUE));
        statsGrid.add(createStatCard("👥 Reporters", "2", Color.GREEN));
        statsGrid.add(createStatCard("🏗️ Projects", "2", Color.ORANGE));
        statsGrid.add(createStatCard("📅 Recent", "2", Color.RED));
        
        panel.add(statsGrid, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Create a statistics card
     */
    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color, 2),
                new EmptyBorder(15, 15, 15, 15)
        ));
        card.setBackground(Color.WHITE);
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(color);
        card.add(titleLabel, BorderLayout.NORTH);
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 36));
        valueLabel.setForeground(color);
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(valueLabel, BorderLayout.CENTER);
        
        return card;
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
     * Show about dialog
     */
    private void showAboutDialog(java.awt.event.ActionEvent e) {
        String message = """
            Daily Field Report Management System v1.0
            
            A professional desktop application for managing
            construction and field operation reports.
            
            Features:
            • Modern GUI interface
            • Comprehensive field report forms
            • Export capabilities
            • Statistics and reporting
            • Professional validation
            
            Technology Stack:
            • Java 23 with Swing
            • Maven Build System
            • Object-Oriented Design
            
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
        // Set system look and feel
        try {
            // UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Create and show GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            System.out.println("🚀 Starting Daily Field Report GUI Application...");
            System.out.println("==================================================");
            
            try {
                SimpleDailyFieldReportGUI app = new SimpleDailyFieldReportGUI();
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