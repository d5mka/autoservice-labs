package ru.sfedu.autoservice.model;

import java.time.LocalDateTime;

public class Document extends Entity {
    private DocumentType documentType;
    private String name;
    private String fileUrl;
    private LocalDateTime issuedAt;
    private Long workOrderId;
    private Long paymentId;

    public DocumentType getDocumentType() { return documentType; }
    public void setDocumentType(DocumentType documentType) { this.documentType = documentType; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getFileUrl() { return fileUrl; }
    public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }
    public LocalDateTime getIssuedAt() { return issuedAt; }
    public void setIssuedAt(LocalDateTime issuedAt) { this.issuedAt = issuedAt; }
    public Long getWorkOrderId() { return workOrderId; }
    public void setWorkOrderId(Long workOrderId) { this.workOrderId = workOrderId; }
    public Long getPaymentId() { return paymentId; }
    public void setPaymentId(Long paymentId) { this.paymentId = paymentId; }
}
