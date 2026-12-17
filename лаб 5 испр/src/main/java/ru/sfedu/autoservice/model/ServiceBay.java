package ru.sfedu.autoservice.model;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvCustomBindByName;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "serviceBay")
public class ServiceBay extends Entity {
    @CsvBindByName
    private String name;
    @CsvBindByName
    private String bayType;
    @CsvBindByName
    private boolean active;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBayType() { return bayType; }
    public void setBayType(String bayType) { this.bayType = bayType; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
