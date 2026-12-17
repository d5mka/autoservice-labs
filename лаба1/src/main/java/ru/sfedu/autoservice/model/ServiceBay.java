package ru.sfedu.autoservice.model;

public class ServiceBay extends Entity {
    private String name;
    private String bayType;
    private boolean active;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBayType() { return bayType; }
    public void setBayType(String bayType) { this.bayType = bayType; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
