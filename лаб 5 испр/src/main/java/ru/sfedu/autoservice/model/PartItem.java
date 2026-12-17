package ru.sfedu.autoservice.model;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvCustomBindByName;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

/** Запчасть в заказе. amount = quantity * unitPrice. unitPrice — цена продажи на момент добавления. */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "partItem")
public class PartItem extends WorkOrderLine {
    @CsvBindByName
    private Long partId;
    @CsvBindByName
    private int quantity;
    @CsvCustomBindByName(converter = ru.sfedu.autoservice.provider.csv.FlexibleEnumConverter.class)
    private ReservationStatus reservationStatus;

    public Long getPartId() { return partId; }
    public void setPartId(Long partId) { this.partId = partId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public ReservationStatus getReservationStatus() { return reservationStatus; }
    public void setReservationStatus(ReservationStatus reservationStatus) { this.reservationStatus = reservationStatus; }
}
