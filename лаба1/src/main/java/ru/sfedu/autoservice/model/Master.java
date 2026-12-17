package ru.sfedu.autoservice.model;

import java.math.BigDecimal;

public class Master extends User {
    private String specialization;
    private boolean available;
    private BigDecimal hourlyRate;

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public BigDecimal getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(BigDecimal hourlyRate) { this.hourlyRate = hourlyRate; }
}
