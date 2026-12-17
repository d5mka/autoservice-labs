package ru.sfedu.autoservice.model;

import java.time.LocalDateTime;

public class TireStorage extends Entity {
    private Long vehicleId;
    private Season season;
    private String tireSize;
    private int quantity;
    private String storageLocation;
    private TireStorageStatus status;
    private LocalDateTime acceptedAt;
    private LocalDateTime releasedAt;

    public Long getVehicleId() { return vehicleId; }
    public void setVehicleId(Long vehicleId) { this.vehicleId = vehicleId; }
    public Season getSeason() { return season; }
    public void setSeason(Season season) { this.season = season; }
    public String getTireSize() { return tireSize; }
    public void setTireSize(String tireSize) { this.tireSize = tireSize; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getStorageLocation() { return storageLocation; }
    public void setStorageLocation(String storageLocation) { this.storageLocation = storageLocation; }
    public TireStorageStatus getStatus() { return status; }
    public void setStatus(TireStorageStatus status) { this.status = status; }
    public LocalDateTime getAcceptedAt() { return acceptedAt; }
    public void setAcceptedAt(LocalDateTime acceptedAt) { this.acceptedAt = acceptedAt; }
    public LocalDateTime getReleasedAt() { return releasedAt; }
    public void setReleasedAt(LocalDateTime releasedAt) { this.releasedAt = releasedAt; }
}
