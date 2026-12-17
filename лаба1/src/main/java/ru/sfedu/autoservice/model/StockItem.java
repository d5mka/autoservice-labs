package ru.sfedu.autoservice.model;

import java.time.LocalDateTime;

public class StockItem extends Entity {
    private Long partId;
    private int quantity;
    private int reservedQuantity;
    private int minQuantity;
    private String location;
    private LocalDateTime updatedAt;

    public Long getPartId() { return partId; }
    public void setPartId(Long partId) { this.partId = partId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public int getReservedQuantity() { return reservedQuantity; }
    public void setReservedQuantity(int reservedQuantity) { this.reservedQuantity = reservedQuantity; }
    public int getMinQuantity() { return minQuantity; }
    public void setMinQuantity(int minQuantity) { this.minQuantity = minQuantity; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
