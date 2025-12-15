package com.gaurav.nextbillion.service;

import com.gaurav.nextbillion.dto.CustomRoutePoint;
import com.gaurav.nextbillion.dto.CustomRouteResponse;
import com.gaurav.nextbillion.dto.JobIdToPriority;
import com.gaurav.nextbillion.dto.RouteResponse;
import com.gaurav.nextbillion.dto.nb.NBRawResponse;
import com.gaurav.nextbillion.dto.nb.NBRawResponse.NBStep;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RouteTransformationService {

    public CustomRouteResponse transform(NBRawResponse raw, List<JobIdToPriority> jobs) {

        // Map jobId → priority
        Map<String, Integer> priorityMap = jobs.stream()
            .collect(Collectors.toMap(JobIdToPriority::getJobId, JobIdToPriority::getPriority));

        List<NBStep> steps = new ArrayList<>();
        if (raw.getResult() != null && raw.getResult().getRoutes() != null && raw.getResult().getRoutes().getFirst() != null) {
            steps = raw.getResult().getRoutes().getFirst().getSteps();
        }

        List<CustomRoutePoint> points = new ArrayList<>();
        if (steps != null) {
            points = steps.stream()
                .map(step -> convertStop(step, priorityMap))
                .sorted(Comparator.comparingInt(CustomRoutePoint::getPriority).reversed()) // high → low
                .toList();
        }


        // Build routes map "000", "001", ...
        Map<String, CustomRoutePoint> routesMap = new LinkedHashMap<>();
        int index = 0;
        for (CustomRoutePoint p : points) {
            routesMap.put(String.format("%03d", index++), p);
        }

        // Build final response
        CustomRouteResponse response = new CustomRouteResponse();
        response.setId(UUID.randomUUID().toString());
        response.setTransporter(null);
        response.setRouteResponse(new RouteResponse(routesMap));

        return response;
    }

    private CustomRoutePoint convertStop(NBStep stop, Map<String, Integer> priorityMap) {
        CustomRoutePoint p = new CustomRoutePoint();

        p.setRid(stop.getId());
        p.setType(stop.getType()); // ORIGIN / MID / END
        p.setStatus("");
        p.setAddress(stop.getAddress());
        p.setLocation(stop.getLocation());
        p.setPackages(stop.getPackages() != null ? stop.getPackages() : List.of());
        p.setPharmacy("");
        p.setDropCount(p.getPackages().size());
        p.setPickCount(0);
        p.setTotalCount(p.getPackages().size());

        p.setGeoLocation(stop.getLocation());
        p.setEstimatedMiles(stop.getTravelDistance());
        p.setEstimatedArrival(stop.getArrivalTime());
        p.setOriginalLocation(stop.getLocation());

        // priority (default 0)
        int priority = 0;
        if (stop.getJobId() != null && priorityMap.containsKey(stop.getJobId())) {
            priority = priorityMap.get(stop.getJobId());
        }
        p.setPriority(priority);

        return p;
    }
}

