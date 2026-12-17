package ru.sfedu.autoservice.model;

public class Client extends User {
    private int loyaltyPoints;
    private String companyName;
    private PaymentMethod preferredPaymentMethod;

    public int getLoyaltyPoints() { return loyaltyPoints; }
    public void setLoyaltyPoints(int loyaltyPoints) { this.loyaltyPoints = loyaltyPoints; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public PaymentMethod getPreferredPaymentMethod() { return preferredPaymentMethod; }
    public void setPreferredPaymentMethod(PaymentMethod preferredPaymentMethod) { this.preferredPaymentMethod = preferredPaymentMethod; }
}
