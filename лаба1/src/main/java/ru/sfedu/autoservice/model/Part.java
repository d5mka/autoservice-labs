package ru.sfedu.autoservice.model;

import java.math.BigDecimal;

public class Part extends Entity {
    private String sku;
    private String name;
    private String brand;
    private String unit;
    private BigDecimal purchasePrice;
    private BigDecimal salePrice;
    private boolean active;

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    public BigDecimal getPurchasePrice() { return purchasePrice; }
    public void setPurchasePrice(BigDecimal purchasePrice) { this.purchasePrice = purchasePrice; }
    public BigDecimal getSalePrice() { return salePrice; }
    public void setSalePrice(BigDecimal salePrice) { this.salePrice = salePrice; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
