package com.gaurav.nextbillion.dto.nb;

public class NBVehicle {
    private String id;
    private Integer start_index;
    private Integer end_index;
    private int capacity[]; // optional

    public NBVehicle() {}

    public NBVehicle(String id, Integer start_index) {
        this.id = id;
        this.start_index = start_index;
    }

    // getters/setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Integer getStart_index() { return start_index; }
    public void setStart_index(Integer start_index) { this.start_index = start_index; }
}
