package ru.sfedu.autoservice.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class WorkOrder extends Entity {
    private String number;
    private Long clientId;
    private Long vehicleId;
    private WorkOrderStatus status;
    private BigDecimal totalPrice;
    private LocalDateTime createdAt;
    private LocalDateTime closedAt;
    private String cancellationReason;
    private boolean clientApproved;

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }
    public Long getVehicleId() { return vehicleId; }
    public void setVehicleId(Long vehicleId) { this.vehicleId = vehicleId; }
    public WorkOrderStatus getStatus() { return status; }
    public void setStatus(WorkOrderStatus status) { this.status = status; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getClosedAt() { return closedAt; }
    public void setClosedAt(LocalDateTime closedAt) { this.closedAt = closedAt; }
    public String getCancellationReason() { return cancellationReason; }
    public void setCancellationReason(String cancellationReason) { this.cancellationReason = cancellationReason; }
    public boolean isClientApproved() { return clientApproved; }
    public void setClientApproved(boolean clientApproved) { this.clientApproved = clientApproved; }
}
