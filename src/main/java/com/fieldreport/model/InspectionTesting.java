package com.fieldreport.model;

/**
 * Inspection Testing Model
 * Represents inspection and testing activities performed on site
 */
public class InspectionTesting {
    
    private String testType;
    private String inspector;
    private String agency;
    private String remarks;
    private String status;
    
    public InspectionTesting() {}
    
    public InspectionTesting(String testType, String inspector, String agency, String remarks) {
        this.testType = testType;
        this.inspector = inspector;
        this.agency = agency;
        this.remarks = remarks;
        this.status = "In Progress";
    }
    
    // Getters and Setters
    public String getTestType() { return testType; }
    public void setTestType(String testType) { this.testType = testType; }
    
    public String getInspector() { return inspector; }
    public void setInspector(String inspector) { this.inspector = inspector; }
    
    public String getAgency() { return agency; }
    public void setAgency(String agency) { this.agency = agency; }
    
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return String.format("%s by %s (%s) - Status: %s", 
                testType != null ? testType : "N/A",
                inspector != null ? inspector : "N/A",
                agency != null ? agency : "N/A",
                status != null ? status : "N/A");
    }
}