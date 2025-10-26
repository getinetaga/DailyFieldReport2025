package com.fieldreport.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import main.java.com.fieldreport.service.FieldReportService;

/**
 * Statistics Panel
 * 
 * Displays statistics and analytics about field reports
 */
public class StatisticsPanel extends JPanel {
    
    private final FieldReportService fieldReportService;
    private JLabel totalReportsLabel;
    private JLabel reportersLabel;
    private JLabel projectsLabel;
    private JLabel recentReportsLabel;
    
    public StatisticsPanel(FieldReportService fieldReportService) {
        this.fieldReportService = fieldReportService;
        initializeUI();
        updateStatistics();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("📊 Report Statistics");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBorder(new EmptyBorder(0, 0, 20, 0));
        add(titleLabel, BorderLayout.NORTH);
        
        // Statistics cards
        add(createStatisticsPanel(), BorderLayout.CENTER);
        
        // Refresh button
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton refreshButton = new JButton("🔄 Refresh Statistics");
        refreshButton.addActionListener(e -> updateStatistics());
        buttonPanel.add(refreshButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createStatisticsPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 20, 20));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Total Reports Card
        panel.add(createStatCard("📋 Total Reports", "0", "Total number of field reports", Color.BLUE));
        
        // Reporters Card
        panel.add(createStatCard("👥 Reporters", "0", "Number of different reporters", Color.GREEN));
        
        // Projects Card
        panel.add(createStatCard("🏗️ Projects", "0", "Number of active projects", Color.ORANGE));
        
        // Recent Reports Card
        panel.add(createStatCard("📅 Recent Reports", "0", "Reports from last 7 days", Color.RED));
        
        return panel;
    }
    
    private JPanel createStatCard(String title, String value, String description, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color, 2),
                new EmptyBorder(15, 15, 15, 15)
        ));
        card.setBackground(Color.WHITE);
        
        // Title
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(color);
        card.add(titleLabel, BorderLayout.NORTH);
        
        // Value
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 36));
        valueLabel.setForeground(color);
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(valueLabel, BorderLayout.CENTER);
        
        // Store reference to value label for updates
        if (title.contains("Total Reports")) {
            totalReportsLabel = valueLabel;
        } else if (title.contains("Reporters")) {
            reportersLabel = valueLabel;
        } else if (title.contains("Projects")) {
            projectsLabel = valueLabel;
        } else if (title.contains("Recent")) {
            recentReportsLabel = valueLabel;
        }
        
        // Description
        JLabel descLabel = new JLabel("<html><center>" + description + "</center></html>");
        descLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        descLabel.setForeground(Color.GRAY);
        descLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(descLabel, BorderLayout.SOUTH);
        
        return card;
    }
    
    public void updateStatistics() {
        try {
            FieldReportService.ReportStatistics stats = fieldReportService.getStatistics();
            
            totalReportsLabel.setText(String.valueOf(stats.totalReports));
            reportersLabel.setText(String.valueOf(stats.reportersCount));
            projectsLabel.setText(String.valueOf(stats.projectsCount));
            recentReportsLabel.setText(String.valueOf(stats.recentReports));
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error updating statistics: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}