package com.gaurav.nextbillion.dto.nb;

public class NBJob {
    private String id;
    private int location_index;
    private int service; // seconds
    private Integer priority; // numeric priority accepted by API
    private String description;

    public NBJob() {}

    public NBJob(String id, int location_index, int service, Integer priority, String description) {
        this.id = id;
        this.location_index = location_index;
        this.service = service;
        this.priority = priority;
        this.description = description;
    }

    // getters/setters omitted for brevity - add them
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public int getLocation_index() { return location_index; }
    public void setLocation_index(int location_index) { this.location_index = location_index; }

    public int getService() { return service; }
    public void setService(int service) { this.service = service; }

    public Integer getPriority() { return priority; }
    public void setPriority(Integer priority) { this.priority = priority; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
