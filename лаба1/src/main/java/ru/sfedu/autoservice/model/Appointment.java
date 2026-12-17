package ru.sfedu.autoservice.model;

import java.time.LocalDateTime;

public class Appointment extends Entity {
    private Long workOrderId;
    private Long masterId;
    private Long serviceBayId;
    private LocalDateTime scheduledAt;
    private AppointmentStatus status;
    private String comment;
    private LocalDateTime createdAt;

    public Long getWorkOrderId() { return workOrderId; }
    public void setWorkOrderId(Long workOrderId) { this.workOrderId = workOrderId; }
    public Long getMasterId() { return masterId; }
    public void setMasterId(Long masterId) { this.masterId = masterId; }
    public Long getServiceBayId() { return serviceBayId; }
    public void setServiceBayId(Long serviceBayId) { this.serviceBayId = serviceBayId; }
    public LocalDateTime getScheduledAt() { return scheduledAt; }
    public void setScheduledAt(LocalDateTime scheduledAt) { this.scheduledAt = scheduledAt; }
    public AppointmentStatus getStatus() { return status; }
    public void setStatus(AppointmentStatus status) { this.status = status; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
