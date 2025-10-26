package com.fieldreport.model;

/**
 * Personnel On Site Model
 * Represents personnel/workers present at the construction site
 */
public class PersonnelOnSite {
    
    private String company;
    private String trade;
    private int numberOfWorkers;
    private double hoursWorked;
    private String supervisor;
    
    public PersonnelOnSite() {}
    
    public PersonnelOnSite(String company, String trade, int numberOfWorkers, double hoursWorked, String supervisor) {
        this.company = company;
        this.trade = trade;
        this.numberOfWorkers = numberOfWorkers;
        this.hoursWorked = hoursWorked;
        this.supervisor = supervisor;
    }
    
    // Getters and Setters
    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
    
    public String getTrade() { return trade; }
    public void setTrade(String trade) { this.trade = trade; }
    
    public int getNumberOfWorkers() { return numberOfWorkers; }
    public void setNumberOfWorkers(int numberOfWorkers) { this.numberOfWorkers = numberOfWorkers; }
    
    public double getHoursWorked() { return hoursWorked; }
    public void setHoursWorked(double hoursWorked) { this.hoursWorked = hoursWorked; }
    
    public String getSupervisor() { return supervisor; }
    public void setSupervisor(String supervisor) { this.supervisor = supervisor; }
    
    @Override
    public String toString() {
        return String.format("%s - %s (%d workers, %.1f hrs)", 
                company != null ? company : "N/A", 
                trade != null ? trade : "N/A", 
                numberOfWorkers, hoursWorked);
    }
}