package ru.sfedu.autoservice.model;

import java.math.BigDecimal;

/** Работа мастера. amount = hours * unitPrice, unitPrice берётся из ставки мастера. */
public class LaborItem extends WorkOrderLine {
    private Long masterId;
    private BigDecimal hours;

    public Long getMasterId() { return masterId; }
    public void setMasterId(Long masterId) { this.masterId = masterId; }
    public BigDecimal getHours() { return hours; }
    public void setHours(BigDecimal hours) { this.hours = hours; }
}
