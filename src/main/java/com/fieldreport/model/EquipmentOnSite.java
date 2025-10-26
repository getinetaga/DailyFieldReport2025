package com.fieldreport.model;

/**
 * Equipment On Site Model
 * Represents equipment present and operating at the construction site
 */
public class EquipmentOnSite {
    
    private String equipmentType;
    private String size;
    private int quantity;
    private String operatingStatus;
    private String idleReason;
    
    public EquipmentOnSite() {}
    
    public EquipmentOnSite(String equipmentType, String size, int quantity, String operatingStatus) {
        this.equipmentType = equipmentType;
        this.size = size;
        this.quantity = quantity;
        this.operatingStatus = operatingStatus;
    }
    
    // Getters and Setters
    public String getEquipmentType() { return equipmentType; }
    public void setEquipmentType(String equipmentType) { this.equipmentType = equipmentType; }
    
    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }
    
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    
    public String getOperatingStatus() { return operatingStatus; }
    public void setOperatingStatus(String operatingStatus) { this.operatingStatus = operatingStatus; }
    
    public String getIdleReason() { return idleReason; }
    public void setIdleReason(String idleReason) { this.idleReason = idleReason; }
    
    @Override
    public String toString() {
        return String.format("%s (%s) - Qty: %d, Status: %s", 
                equipmentType != null ? equipmentType : "N/A",
                size != null ? size : "N/A",
                quantity,
                operatingStatus != null ? operatingStatus : "N/A");
    }
}