package ru.sfedu.autoservice.model;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvCustomBindByName;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

import java.time.LocalDateTime;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "tireStorage")
public class TireStorage extends Entity {
    @CsvBindByName
    private Long vehicleId;
    @CsvCustomBindByName(converter = ru.sfedu.autoservice.provider.csv.FlexibleEnumConverter.class)
    private Season season;
    @CsvBindByName
    private String tireSize;
    @CsvBindByName
    private int quantity;
    @CsvBindByName
    private String storageLocation;
    @CsvCustomBindByName(converter = ru.sfedu.autoservice.provider.csv.FlexibleEnumConverter.class)
    private TireStorageStatus status;
    @CsvCustomBindByName(converter = ru.sfedu.autoservice.provider.csv.TemporalConverter.class)
    @XmlJavaTypeAdapter(LocalDateTimeAdapter.class)
    private LocalDateTime acceptedAt;
    @CsvCustomBindByName(converter = ru.sfedu.autoservice.provider.csv.TemporalConverter.class)
    @XmlJavaTypeAdapter(LocalDateTimeAdapter.class)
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
