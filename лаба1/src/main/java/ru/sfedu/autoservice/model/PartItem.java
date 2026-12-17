package ru.sfedu.autoservice.model;

/** Запчасть в заказе. amount = quantity * unitPrice. unitPrice — цена продажи на момент добавления. */
public class PartItem extends WorkOrderLine {
    private Long partId;
    private int quantity;
    private ReservationStatus reservationStatus;

    public Long getPartId() { return partId; }
    public void setPartId(Long partId) { this.partId = partId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public ReservationStatus getReservationStatus() { return reservationStatus; }
    public void setReservationStatus(ReservationStatus reservationStatus) { this.reservationStatus = reservationStatus; }
}
