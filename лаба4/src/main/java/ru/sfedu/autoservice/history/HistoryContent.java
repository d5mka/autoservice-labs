package ru.sfedu.autoservice.history;

import java.util.Date;
import java.util.Map;

public class HistoryContent {
    private String id;
    private String className;
    private Date createdDate;
    private String actor;
    private String methodName;
    private Map<String, Object> object;
    private OperationStatus status;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }
    public Date getCreatedDate() { return createdDate; }
    public void setCreatedDate(Date createdDate) { this.createdDate = createdDate; }
    public String getActor() { return actor; }
    public void setActor(String actor) { this.actor = actor; }
    public String getMethodName() { return methodName; }
    public void setMethodName(String methodName) { this.methodName = methodName; }
    public Map<String, Object> getObject() { return object; }
    public void setObject(Map<String, Object> object) { this.object = object; }
    public OperationStatus getStatus() { return status; }
    public void setStatus(OperationStatus status) { this.status = status; }
}
