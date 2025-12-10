package com.gaurav.nextbillion.dto;

public class OrderRequest {
    private String id;           // your order id
    private double latitude;
    private double longitude;
    private Integer serviceSeconds; // service time in seconds
    private String priority;     // HIGH, MEDIUM, LOW or numeric in string

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    public Integer getServiceSeconds() { return serviceSeconds; }
    public void setServiceSeconds(Integer serviceSeconds) { this.serviceSeconds = serviceSeconds; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
}
