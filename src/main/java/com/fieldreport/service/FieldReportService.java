package com.fieldreport.service;

import com.fieldreport.model.FieldReport;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Field Report Service
 * 
 * Provides business logic and data management for field reports
 */
public class FieldReportService {
    
    private List<FieldReport> reports;
    
    public FieldReportService() {
        this.reports = new ArrayList<>();
        initializeWithSampleData();
    }
    
    /**
     * Create a new field report
     */
    public FieldReport createReport(FieldReport report) {
        if (report != null) {
            reports.add(report);
        }
        return report;
    }
    
    /**
     * Get all field reports
     */
    public List<FieldReport> getAllReports() {
        return new ArrayList<>(reports);
    }
    
    /**
     * Get reports by date
     */
    public List<FieldReport> getReportsByDate(LocalDate date) {
        return reports.stream()
                .filter(report -> report.getDate().equals(date))
                .collect(Collectors.toList());
    }
    
    /**
     * Get reports by reporter
     */
    public List<FieldReport> getReportsByReporter(String reporter) {
        return reports.stream()
                .filter(report -> report.getReporterName() != null && 
                        report.getReporterName().toLowerCase().contains(reporter.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    /**
     * Get reports by project
     */
    public List<FieldReport> getReportsByProject(String project) {
        return reports.stream()
                .filter(report -> report.getProjectName() != null && 
                        report.getProjectName().toLowerCase().contains(project.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    /**
     * Get report statistics
     */
    public ReportStatistics getStatistics() {
        ReportStatistics stats = new ReportStatistics();
        stats.totalReports = reports.size();
        stats.reportersCount = (int) reports.stream()
                .map(FieldReport::getReporterName)
                .distinct()
                .count();
        stats.projectsCount = (int) reports.stream()
                .map(FieldReport::getProjectName)
                .distinct()
                .count();
        stats.recentReports = reports.stream()
                .filter(report -> report.getDate().isAfter(LocalDate.now().minusDays(7)))
                .collect(Collectors.toList()).size();
        
        return stats;
    }
    
    /**
     * Initialize with sample data for demonstration
     */
    private void initializeWithSampleData() {
        FieldReport sample1 = new FieldReport("John Smith", "Downtown Construction Site", "City Center Plaza");
        sample1.setProjectNumber("CC-2025-001");
        sample1.setDate(LocalDate.now().minusDays(1));
        sample1.setWeatherConditionsAM("Sunny");
        sample1.setWeatherConditionsPM("Partly Cloudy");
        sample1.setHighTemperature(75);
        sample1.setLowTemperature(58);
        sample1.setWorkDescription("Foundation pouring for building A");
        sample1.setSafetyMeetingHeld(true);
        sample1.setDigitalSignature("John Smith");
        
        FieldReport sample2 = new FieldReport("Maria Rodriguez", "Highway Bridge Site", "I-95 Bridge Replacement");
        sample2.setProjectNumber("BR-2025-002");
        sample2.setDate(LocalDate.now().minusDays(2));
        sample2.setWeatherConditionsAM("Overcast");
        sample2.setWeatherConditionsPM("Light Rain");
        sample2.setHighTemperature(62);
        sample2.setLowTemperature(45);
        sample2.setWorkDescription("Steel beam installation and welding");
        sample2.setSafetyMeetingHeld(true);
        sample2.setDigitalSignature("Maria Rodriguez");
        
        reports.add(sample1);
        reports.add(sample2);
    }
    
    /**
     * Statistics data class
     */
    public static class ReportStatistics {
        public int totalReports;
        public int reportersCount;
        public int projectsCount;
        public int recentReports;
        
        @Override
        public String toString() {
            return String.format("Total Reports: %d, Reporters: %d, Projects: %d, Recent: %d",
                    totalReports, reportersCount, projectsCount, recentReports);
        }
    }
}