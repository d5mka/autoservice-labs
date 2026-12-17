package ru.sfedu.autoservice.model;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvCustomBindByName;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

import java.math.BigDecimal;

/** Работа мастера. amount = hours * unitPrice, unitPrice берётся из ставки мастера. */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "laborItem")
public class LaborItem extends WorkOrderLine {
    @CsvBindByName
    private Long masterId;
    @CsvBindByName
    private BigDecimal hours;

    public Long getMasterId() { return masterId; }
    public void setMasterId(Long masterId) { this.masterId = masterId; }
    public BigDecimal getHours() { return hours; }
    public void setHours(BigDecimal hours) { this.hours = hours; }
}
