package com.fieldreport.service;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.fieldreport.model.FieldReport;

/**
 * Report Export Service
 * 
 * Handles exporting field reports to various formats
 */
public class ReportExportService {
    
    private static final String EXPORT_DIR = "./exports/";
    
    public ReportExportService() {
        // Create exports directory if it doesn't exist
        new java.io.File(EXPORT_DIR).mkdirs();
    }
    
    /**
     * Export single report to HTML format
     */
    public String exportToHTML(FieldReport report) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String filename = EXPORT_DIR + "FieldReport_" + timestamp + ".html";
        
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(generateHTMLContent(report));
            return filename;
        } catch (IOException e) {
            throw new RuntimeException("Failed to export report to HTML: " + e.getMessage(), e);
        }
    }
    
    /**
     * Export single report to text format
     */
    public String exportToText(FieldReport report) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String filename = EXPORT_DIR + "FieldReport_" + timestamp + ".txt";
        
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(generateTextContent(report));
            return filename;
        } catch (IOException e) {
            throw new RuntimeException("Failed to export report to text: " + e.getMessage(), e);
        }
    }
    
    /**
     * Export multiple reports to HTML
     */
    public String exportMultipleToHTML(List<FieldReport> reports) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String filename = EXPORT_DIR + "FieldReports_Collection_" + timestamp + ".html";
        
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(generateMultipleHTMLContent(reports));
            return filename;
        } catch (IOException e) {
            throw new RuntimeException("Failed to export reports to HTML: " + e.getMessage(), e);
        }
    }
    
    /**
     * Generate HTML content for a single report
     */
    private String generateHTMLContent(FieldReport report) {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n");
        html.append("<html lang=\"en\">\n");
        html.append("<head>\n");
        html.append("    <meta charset=\"UTF-8\">\n");
        html.append("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
        html.append("    <title>Daily Field Report - ").append(report.getDate()).append("</title>\n");
        html.append("    <style>\n");
        html.append("        body { font-family: Arial, sans-serif; margin: 20px; line-height: 1.6; }\n");
        html.append("        .header { text-align: center; border-bottom: 2px solid #333; padding-bottom: 10px; margin-bottom: 20px; }\n");
        html.append("        .section { margin-bottom: 20px; }\n");
        html.append("        .section-title { font-weight: bold; font-size: 16px; margin-bottom: 10px; color: #333; }\n");
        html.append("        .field { margin-bottom: 8px; }\n");
        html.append("        .field-label { font-weight: bold; display: inline-block; width: 150px; }\n");
        html.append("        .signature { text-align: right; margin-top: 40px; }\n");
        html.append("    </style>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        
        // Header
        html.append("    <div class=\"header\">\n");
        html.append("        <h1>🏗️ DAILY FIELD REPORT</h1>\n");
        html.append("        <h2>").append(report.getProjectName() != null ? report.getProjectName() : "N/A").append("</h2>\n");
        html.append("    </div>\n");
        
        // Basic Information
        html.append("    <div class=\"section\">\n");
        html.append("        <div class=\"section-title\">📋 BASIC INFORMATION</div>\n");
        html.append("        <div class=\"field\"><span class=\"field-label\">Date:</span> ").append(report.getDate()).append("</div>\n");
        html.append("        <div class=\"field\"><span class=\"field-label\">Reporter:</span> ").append(report.getReporterName() != null ? report.getReporterName() : "N/A").append("</div>\n");
        html.append("        <div class=\"field\"><span class=\"field-label\">Location:</span> ").append(report.getLocation() != null ? report.getLocation() : "N/A").append("</div>\n");
        html.append("        <div class=\"field\"><span class=\"field-label\">Project Number:</span> ").append(report.getProjectNumber() != null ? report.getProjectNumber() : "N/A").append("</div>\n");
        html.append("    </div>\n");
        
        // Weather Conditions
        html.append("    <div class=\"section\">\n");
        html.append("        <div class=\"section-title\">🌤️ WEATHER CONDITIONS</div>\n");
        html.append("        <div class=\"field\"><span class=\"field-label\">Morning:</span> ").append(report.getWeatherConditionsAM() != null ? report.getWeatherConditionsAM() : "N/A").append("</div>\n");
        html.append("        <div class=\"field\"><span class=\"field-label\">Evening:</span> ").append(report.getWeatherConditionsPM() != null ? report.getWeatherConditionsPM() : "N/A").append("</div>\n");
        html.append("        <div class=\"field\"><span class=\"field-label\">High Temp:</span> ").append(report.getHighTemperature()).append("°F</div>\n");
        html.append("        <div class=\"field\"><span class=\"field-label\">Low Temp:</span> ").append(report.getLowTemperature()).append("°F</div>\n");
        html.append("    </div>\n");
        
        // Work Description
        html.append("    <div class=\"section\">\n");
        html.append("        <div class=\"section-title\">🔨 WORK PERFORMED</div>\n");
        html.append("        <div class=\"field\">").append(report.getWorkDescription() != null ? report.getWorkDescription() : "No work description provided.").append("</div>\n");
        html.append("    </div>\n");
        
        // Safety
        html.append("    <div class=\"section\">\n");
        html.append("        <div class=\"section-title\">🦺 SAFETY INFORMATION</div>\n");
        html.append("        <div class=\"field\"><span class=\"field-label\">Safety Meeting:</span> ").append(report.isSafetyMeetingHeld() ? "Yes" : "No").append("</div>\n");
        html.append("        <div class=\"field\"><span class=\"field-label\">Incidents:</span> ").append(report.isIncidentsOccurred() ? "Yes" : "No").append("</div>\n");
        html.append("    </div>\n");
        
        // Signature
        html.append("    <div class=\"signature\">\n");
        html.append("        <div class=\"field\"><span class=\"field-label\">Digital Signature:</span> ").append(report.getDigitalSignature() != null ? report.getDigitalSignature() : "N/A").append("</div>\n");
        html.append("        <div class=\"field\"><span class=\"field-label\">Generated:</span> ").append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))).append("</div>\n");
        html.append("    </div>\n");
        
        html.append("</body>\n");
        html.append("</html>");
        
        return html.toString();
    }
    
    /**
     * Generate text content for a single report
     */
    private String generateTextContent(FieldReport report) {
        StringBuilder text = new StringBuilder();
        text.append("=====================================\n");
        text.append("       DAILY FIELD REPORT\n");
        text.append("=====================================\n\n");
        
        text.append("Project: ").append(report.getProjectName() != null ? report.getProjectName() : "N/A").append("\n");
        text.append("Date: ").append(report.getDate()).append("\n");
        text.append("Reporter: ").append(report.getReporterName() != null ? report.getReporterName() : "N/A").append("\n");
        text.append("Location: ").append(report.getLocation() != null ? report.getLocation() : "N/A").append("\n");
        text.append("Project Number: ").append(report.getProjectNumber() != null ? report.getProjectNumber() : "N/A").append("\n\n");
        
        text.append("WEATHER CONDITIONS:\n");
        text.append("Morning: ").append(report.getWeatherConditionsAM() != null ? report.getWeatherConditionsAM() : "N/A").append("\n");
        text.append("Evening: ").append(report.getWeatherConditionsPM() != null ? report.getWeatherConditionsPM() : "N/A").append("\n");
        text.append("High Temperature: ").append(report.getHighTemperature()).append("°F\n");
        text.append("Low Temperature: ").append(report.getLowTemperature()).append("°F\n\n");
        
        text.append("WORK PERFORMED:\n");
        text.append(report.getWorkDescription() != null ? report.getWorkDescription() : "No work description provided.").append("\n\n");
        
        text.append("SAFETY INFORMATION:\n");
        text.append("Safety Meeting Held: ").append(report.isSafetyMeetingHeld() ? "Yes" : "No").append("\n");
        text.append("Incidents Occurred: ").append(report.isIncidentsOccurred() ? "Yes" : "No").append("\n\n");
        
        text.append("SIGNATURE:\n");
        text.append("Digital Signature: ").append(report.getDigitalSignature() != null ? report.getDigitalSignature() : "N/A").append("\n");
        text.append("Generated: ").append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))).append("\n");
        
        return text.toString();
    }
    
    /**
     * Generate HTML content for multiple reports
     */
    private String generateMultipleHTMLContent(List<FieldReport> reports) {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n<html><head><title>Field Reports Collection</title></head><body>\n");
        html.append("<h1>Field Reports Collection</h1>\n");
        
        for (FieldReport report : reports) {
            html.append("<div style='border: 1px solid #ccc; margin: 20px 0; padding: 15px;'>\n");
            html.append("<h3>").append(report.getDisplaySummary()).append("</h3>\n");
            html.append("<p><strong>Reporter:</strong> ").append(report.getReporterName() != null ? report.getReporterName() : "N/A").append("</p>\n");
            html.append("<p><strong>Work:</strong> ").append(report.getWorkDescription() != null ? report.getWorkDescription() : "N/A").append("</p>\n");
            html.append("</div>\n");
        }
        
        html.append("</body></html>");
        return html.toString();
    }
}