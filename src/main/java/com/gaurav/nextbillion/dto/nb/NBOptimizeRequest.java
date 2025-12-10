package com.gaurav.nextbillion.dto.nb;

import java.util.List;

public class NBOptimizeRequest {
    private NBLocation locations;
    private List<NBJob> jobs;
    private List<NBVehicle> vehicles;

    public NBOptimizeRequest() {}

    // getters/setters
    public NBLocation getLocations() { return locations; }
    public void setLocations(NBLocation locations) { this.locations = locations; }

    public List<NBJob> getJobs() { return jobs; }
    public void setJobs(List<NBJob> jobs) { this.jobs = jobs; }

    public List<NBVehicle> getVehicles() { return vehicles; }
    public void setVehicles(List<NBVehicle> vehicles) { this.vehicles = vehicles; }
}
