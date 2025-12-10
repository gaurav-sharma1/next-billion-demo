package com.gaurav.nextbillion.dto;

public class VehicleRequest {
    private String id;
    private double startLat;
    private double startLng;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public double getStartLat() { return startLat; }
    public void setStartLat(double startLat) { this.startLat = startLat; }

    public double getStartLng() { return startLng; }
    public void setStartLng(double startLng) { this.startLng = startLng; }
}
