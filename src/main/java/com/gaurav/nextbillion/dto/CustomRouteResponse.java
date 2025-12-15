package com.gaurav.nextbillion.dto;

import lombok.Data;

@Data
public class CustomRouteResponse {
    private String id;
    private Transporter transporter;
    private RouteResponse routeResponse;
}