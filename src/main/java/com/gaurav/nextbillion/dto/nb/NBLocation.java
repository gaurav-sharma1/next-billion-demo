package com.gaurav.nextbillion.dto.nb;

import java.util.List;

public class NBLocation {
    // NextBillion uses index-based locations; we will send lat,lng strings in "lat,lng" format
    private List<String> location;
    private Integer id;

    public NBLocation() {}
    public NBLocation(List<String> location, Integer id) {
        this.location = location;
        this.id = id;
    }

    public List<String> getLocation() {
        return location;
    }

    public void setLocation(List<String> location) {
        this.location = location;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {this.id = id;}
}
