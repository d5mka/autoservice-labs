package ru.sfedu.autoservice.model;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvCustomBindByName;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "workOrder")
public class WorkOrder extends Entity {
    @CsvBindByName
    private String number;
    @CsvBindByName
    private Long clientId;
    @CsvBindByName
    private Long vehicleId;
    @CsvCustomBindByName(converter = ru.sfedu.autoservice.provider.csv.FlexibleEnumConverter.class)
    private WorkOrderStatus status;
    @CsvBindByName
    private BigDecimal totalPrice;
    @CsvCustomBindByName(converter = ru.sfedu.autoservice.provider.csv.TemporalConverter.class)
    @XmlJavaTypeAdapter(LocalDateTimeAdapter.class)
    private LocalDateTime createdAt;
    @CsvCustomBindByName(converter = ru.sfedu.autoservice.provider.csv.TemporalConverter.class)
    @XmlJavaTypeAdapter(LocalDateTimeAdapter.class)
    private LocalDateTime closedAt;
    @CsvBindByName
    private String cancellationReason;
    @CsvBindByName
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
