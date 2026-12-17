package ru.sfedu.autoservice.model;

import java.time.DayOfWeek;
import java.time.LocalTime;

public class ScheduleSlot extends Entity {
    private Long serviceBayId;
    private DayOfWeek dayOfWeek;
    private LocalTime startTime;
    private LocalTime endTime;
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
