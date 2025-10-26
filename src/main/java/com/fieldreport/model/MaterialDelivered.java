package com.fieldreport.model;

/**
 * Material Delivered Model
 * Represents materials delivered to the construction site
 */
public class MaterialDelivered {
    
    private String material;
    private String supplier;
    private String quantity;
    private String storageLocation;
    private String inspectionStatus;
    
    public MaterialDelivered() {}
    
    public MaterialDelivered(String material, String supplier, String quantity, String storageLocation) {
        this.material = material;
        this.supplier = supplier;
        this.quantity = quantity;
        this.storageLocation = storageLocation;
        this.inspectionStatus = "Pending";
    }
    
    // Getters and Setters
    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }
    
    public String getSupplier() { return supplier; }
    public void setSupplier(String supplier) { this.supplier = supplier; }
    
    public String getQuantity() { return quantity; }
    public void setQuantity(String quantity) { this.quantity = quantity; }
    
    public String getStorageLocation() { return storageLocation; }
    public void setStorageLocation(String storageLocation) { this.storageLocation = storageLocation; }
    
    public String getInspectionStatus() { return inspectionStatus; }
    public void setInspectionStatus(String inspectionStatus) { this.inspectionStatus = inspectionStatus; }
    
    @Override
    public String toString() {
        return String.format("%s - %s (Qty: %s, Status: %s)", 
                material != null ? material : "N/A",
                supplier != null ? supplier : "N/A",
                quantity != null ? quantity : "N/A",
                inspectionStatus != null ? inspectionStatus : "N/A");
    }
}