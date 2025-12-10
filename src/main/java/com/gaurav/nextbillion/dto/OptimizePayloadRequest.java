package com.gaurav.nextbillion.dto;

import java.util.List;

public class OptimizePayloadRequest {
    private List<OrderRequest> orders;
    private List<VehicleRequest> vehicles;

    public List<OrderRequest> getOrders() { return orders; }
    public void setOrders(List<OrderRequest> orders) { this.orders = orders; }
    public List<VehicleRequest> getVehicles() { return vehicles; }
    public void setVehicles(List<VehicleRequest> vehicles) { this.vehicles = vehicles; }
}