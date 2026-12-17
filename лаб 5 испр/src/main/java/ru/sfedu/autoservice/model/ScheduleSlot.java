package ru.sfedu.autoservice.model;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvCustomBindByName;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

import java.time.DayOfWeek;
import java.time.LocalTime;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "scheduleSlot")
public class ScheduleSlot extends Entity {
    @CsvBindByName
    private Long serviceBayId;
    @CsvCustomBindByName(converter = ru.sfedu.autoservice.provider.csv.FlexibleEnumConverter.class)
    private DayOfWeek dayOfWeek;
    @CsvCustomBindByName(converter = ru.sfedu.autoservice.provider.csv.TemporalConverter.class)
    @XmlJavaTypeAdapter(LocalTimeAdapter.class)
    private LocalTime startTime;
    @CsvCustomBindByName(converter = ru.sfedu.autoservice.provider.csv.TemporalConverter.class)
    @XmlJavaTypeAdapter(LocalTimeAdapter.class)
    private LocalTime endTime;
    @CsvBindByName
    private boolean active;

    public Long getServiceBayId() { return serviceBayId; }
    public void setServiceBayId(Long serviceBayId) { this.serviceBayId = serviceBayId; }
    public DayOfWeek getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(DayOfWeek dayOfWeek) { this.dayOfWeek = dayOfWeek; }
    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }
    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
