package com.gaurav.nextbillion.service;

import com.gaurav.nextbillion.client.NextBillionClient;
import com.gaurav.nextbillion.dto.OrderRequest;
import com.gaurav.nextbillion.dto.VehicleRequest;
import com.gaurav.nextbillion.dto.nb.NBJob;
import com.gaurav.nextbillion.dto.nb.NBLocation;
import com.gaurav.nextbillion.dto.nb.NBOptimizeRequest;
import com.gaurav.nextbillion.dto.nb.NBVehicle;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.*;

@Service
public class OptimizationService {

    private final NextBillionClient client;

    // default fallback
    private static final int DEFAULT_PRIORITY = 1; // medium
    // mapping string priorities to numeric weights supported by NB
    private static final Map<String, Integer> PRIORITY_MAP;
    static {
        Map<String, Integer> m = new HashMap<>();
        m.put("CRITICAL", 100);
        m.put("HIGH", 80);
        m.put("MEDIUM", 50);
        m.put("LOW", 1);
        // allow numeric strings too (handled below)
        PRIORITY_MAP = Collections.unmodifiableMap(m);
    }

    public OptimizationService(NextBillionClient client) {
        this.client = client;
    }

    /**
     * Main entry: build NBOptimizeRequest and send it.
     * Returns Mono of the acknowledgement or error.
     */
    public Mono<String> optimizeRoutes(List<OrderRequest> orders, List<VehicleRequest> vehicles) {
        List<String> locations = new ArrayList<>();
        List<String> vehicleLocations = new ArrayList<>();
        Map<String, Integer> orderLocationIndex = new HashMap<>(); // orderId -> index

        List<NBJob> nbJobs = new ArrayList<>();
        for (int i = 0; i < orders.size(); i++) {
            OrderRequest o = orders.get(i);
            String latlng = o.getLatitude() + "," + o.getLongitude();
            locations.add(latlng);
            orderLocationIndex.put(o.getId(), i);

            Integer mappedPriority = mapPriority(o.getPriority());
            int service = (o.getServiceSeconds() != null) ? o.getServiceSeconds() : 0;

            NBJob job = new NBJob(o.getId(), i, service, mappedPriority, "Order " + o.getId());
            nbJobs.add(job);
        }

        List<NBVehicle> nbVehicles = new ArrayList<>();
        for (VehicleRequest v : vehicles) {
            String latlng = v.getStartLat() + "," + v.getStartLng();

            Integer startIdx = 0;
            if (!locations.contains(latlng)) {
                locations.add(latlng);
                startIdx = locations.indexOf(latlng);
            }
            NBVehicle nbv = new NBVehicle(v.getId(), startIdx);
            nbVehicles.add(nbv);
        }

        NBLocation nbLocation = new NBLocation(locations, 1);

        NBOptimizeRequest nbReq = new NBOptimizeRequest();
        nbReq.setLocations(nbLocation);
        nbReq.setJobs(nbJobs);
        nbReq.setVehicles(nbVehicles);

        return client.submitOptimization(nbReq);
    }

    public Mono<String> getResult(String taskId) {
        return client.retrieveResult(taskId);

    }

    /**
     * Translate user-provided priority into a numeric priority recognized by NB.
     * Fallback: default if missing/invalid.
     */
    private Integer mapPriority(String priorityRaw) {
        if (priorityRaw == null) return DEFAULT_PRIORITY;

        String trimmed = priorityRaw.trim().toUpperCase();
        // first handle common strings
        if (PRIORITY_MAP.containsKey(trimmed)) {
            return PRIORITY_MAP.get(trimmed);
        }

        // try parse as integer
        try {
            int val = Integer.parseInt(trimmed);
            // bound check - NB expects positive integers; clamp to [1..100]
            if (val <= 0) return DEFAULT_PRIORITY;
            return Math.min(Math.max(val, 1), 100);
        } catch (NumberFormatException e) {
            // invalid value -> fallback
            return DEFAULT_PRIORITY;
        }
    }
}
