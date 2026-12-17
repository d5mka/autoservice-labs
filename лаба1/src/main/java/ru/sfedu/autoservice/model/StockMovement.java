package ru.sfedu.autoservice.model;

import java.time.LocalDateTime;

public class StockMovement extends Entity {
    private Long stockItemId;
    private MovementType movementType;
    private int quantity;
    private String reason;
    private LocalDateTime createdAt;
    private Long workOrderId;
    private Long partItemId;

    public Long getStockItemId() { return stockItemId; }
    public void setStockItemId(Long stockItemId) { this.stockItemId = stockItemId; }
    public MovementType getMovementType() { return movementType; }
    public void setMovementType(MovementType movementType) { this.movementType = movementType; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public Long getWorkOrderId() { return workOrderId; }
    public void setWorkOrderId(Long workOrderId) { this.workOrderId = workOrderId; }
    public Long getPartItemId() { return partItemId; }
    public void setPartItemId(Long partItemId) { this.partItemId = partItemId; }
}
