package ru.sfedu.autoservice.model;

public enum WorkOrderStatus {
    DRAFT,
    WAITING_APPROVAL,
    IN_PROGRESS,
    WAITING_PARTS,
    QC,
    READY,
    ISSUED,
    CANCELLED
}
