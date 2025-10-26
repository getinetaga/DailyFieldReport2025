package com.fieldreport.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import main.java.com.fieldreport.model.PersonnelOnSite;

/**
 * Field Report Data Model
 * 
 * Represents a comprehensive daily field report with all necessary
 * information for construction and field operations documentation.
 */
public class FieldReport {
    
    // Basic Information
    private String id;
    private LocalDate date;
    private LocalDateTime createdAt;
    private String reporterName;
    private String location;
    private String projectName;
    private String projectNumber;
    
    // Weather Information
    private String weatherConditionsAM;
    private String weatherConditionsPM;
    private int highTemperature;
    private int lowTemperature;
    
    // Work Information
    private String workDescription;
    private String notes;
    
    // Collections
    private List<PersonnelOnSite> personnelList;
    private List<EquipmentOnSite> equipmentList;
    private List<MaterialDelivered> materialsList;
    private List<InspectionTesting> inspectionsList;
    
    // Safety and Compliance
    private boolean safetyMeetingHeld;
    private boolean incidentsOccurred;
    private String digitalSignature;
    private List<String> pictureAttachments;
    private List<String> testReportAttachments;
    
    /**
     * Default constructor
     */
    public FieldReport() {
        this.id = UUID.randomUUID().toString();
        this.date = LocalDate.now();
        this.createdAt = LocalDateTime.now();
        this.personnelList = new ArrayList<>();
        this.equipmentList = new ArrayList<>();
        this.materialsList = new ArrayList<>();
        this.inspectionsList = new ArrayList<>();
        this.pictureAttachments = new ArrayList<>();
        this.testReportAttachments = new ArrayList<>();
    }
    
    /**
     * Constructor with basic information
     */
    public FieldReport(String reporterName, String location, String projectName) {
        this();
        this.reporterName = reporterName;
        this.location = location;
        this.projectName = projectName;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public String getReporterName() { return reporterName; }
    public void setReporterName(String reporterName) { this.reporterName = reporterName; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }
    
    public String getProjectNumber() { return projectNumber; }
    public void setProjectNumber(String projectNumber) { this.projectNumber = projectNumber; }
    
    public String getWeatherConditionsAM() { return weatherConditionsAM; }
    public void setWeatherConditionsAM(String weatherConditionsAM) { this.weatherConditionsAM = weatherConditionsAM; }
    
    public String getWeatherConditionsPM() { return weatherConditionsPM; }
    public void setWeatherConditionsPM(String weatherConditionsPM) { this.weatherConditionsPM = weatherConditionsPM; }
    
    public int getHighTemperature() { return highTemperature; }
    public void setHighTemperature(int highTemperature) { this.highTemperature = highTemperature; }
    
    public int getLowTemperature() { return lowTemperature; }
    public void setLowTemperature(int lowTemperature) { this.lowTemperature = lowTemperature; }
    
    public String getWorkDescription() { return workDescription; }
    public void setWorkDescription(String workDescription) { this.workDescription = workDescription; }
    
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    
    public List<PersonnelOnSite> getPersonnelList() { return personnelList; }
    public void setPersonnelList(List<PersonnelOnSite> personnelList) { this.personnelList = personnelList; }
    
    public List<EquipmentOnSite> getEquipmentList() { return equipmentList; }
    public void setEquipmentList(List<EquipmentOnSite> equipmentList) { this.equipmentList = equipmentList; }
    
    public List<MaterialDelivered> getMaterialsList() { return materialsList; }
    public void setMaterialsList(List<MaterialDelivered> materialsList) { this.materialsList = materialsList; }
    
    public List<InspectionTesting> getInspectionsList() { return inspectionsList; }
    public void setInspectionsList(List<InspectionTesting> inspectionsList) { this.inspectionsList = inspectionsList; }
    
    public boolean isSafetyMeetingHeld() { return safetyMeetingHeld; }
    public void setSafetyMeetingHeld(boolean safetyMeetingHeld) { this.safetyMeetingHeld = safetyMeetingHeld; }
    
    public boolean isIncidentsOccurred() { return incidentsOccurred; }
    public void setIncidentsOccurred(boolean incidentsOccurred) { this.incidentsOccurred = incidentsOccurred; }
    
    public String getDigitalSignature() { return digitalSignature; }
    public void setDigitalSignature(String digitalSignature) { this.digitalSignature = digitalSignature; }
    
    public List<String> getPictureAttachments() { return pictureAttachments; }
    public void setPictureAttachments(List<String> pictureAttachments) { this.pictureAttachments = pictureAttachments; }
    
    public List<String> getTestReportAttachments() { return testReportAttachments; }
    public void setTestReportAttachments(List<String> testReportAttachments) { this.testReportAttachments = testReportAttachments; }
    
    /**
     * Get formatted report summary for display
     */
    public String getDisplaySummary() {
        return String.format("%s - %s (%s)", 
                date.toString(), 
                projectName != null ? projectName : "No Project", 
                location != null ? location : "No Location");
    }
    
    @Override
    public String toString() {
        return String.format("FieldReport{id='%s', date=%s, reporter='%s', project='%s'}", 
                id, date, reporterName, projectName);
    }
}