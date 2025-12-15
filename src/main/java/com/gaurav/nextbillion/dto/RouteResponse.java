package com.gaurav.nextbillion.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RouteResponse {
    private Map<String, CustomRoutePoint> routes;
}
