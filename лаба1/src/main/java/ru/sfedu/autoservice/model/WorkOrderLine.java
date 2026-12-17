package ru.sfedu.autoservice.model;

import java.math.BigDecimal;

/** Общая строка заказ-наряда. Стоимость заказа равна сумме amount всех строк. */
public abstract class WorkOrderLine extends Entity {
    private Long workOrderId;
    private String description;
    private BigDecimal unitPrice;
    private BigDecimal amount;

    public Long getWorkOrderId() { return workOrderId; }
    public void setWorkOrderId(Long workOrderId) { this.workOrderId = workOrderId; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}
