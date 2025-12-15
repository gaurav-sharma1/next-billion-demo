package com.gaurav.nextbillion.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomRoutePoint {
    private String rid;
    private String type;
    private String status;
    private String address;

    private List<Double> location;
    private List<Double> geoLocation;
    private List<Double> originalLocation;

    private List<PackageItem> packages;

    private String pharmacy;
    private int dropCount;
    private int pickCount;
    private int totalCount;

    private double estimatedMiles;
    private String estimatedArrival;

    private int priority; // used for sorting
}