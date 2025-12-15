package com.gaurav.nextbillion.dto.nb;

import com.gaurav.nextbillion.dto.PackageItem;
import lombok.Data;

import java.util.List;

@Data
public class NBRawResponse {
    private Result result;
    private String status;
    private String message;

    @Data
    public static class Result {
        private int code;
        private Summary summary;
        private java.util.List<Route> routes;
        private java.util.Map<String, RoutingProfile> routing_profiles;
    }

    @Data
    public static class Summary {
        private int cost;
        private int routes;
        private int unassigned;
        private int setup;
        private int service;
        private int duration;
        private int waiting_time;
        private int priority;
        private int distance;
    }

    @Data
    public static class Route {
        private String vehicle;
        private int cost;
        private List<NBStep> steps;
        private int service;
        private int duration;
        private int waiting_time;
        private int priority;
        private int distance;
        private String geometry;
        private long internal_id;
        private String profile;
    }

    @Data
    public static class NBStep {
        private String id;
        private String type;
        private String address;
        private List<Double> location;
        private List<PackageItem> packages;
        private double travelDistance;
        private String arrivalTime;

        private String jobId; // important for priority mapping
    }

    @Data
    public static class RoutingProfile {
        private String mode;
    }
}
