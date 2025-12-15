package com.gaurav.nextbillion.service;

import com.gaurav.nextbillion.client.NextBillionClient;
import com.gaurav.nextbillion.dto.CustomRouteResponse;
import com.gaurav.nextbillion.dto.JobIdToPriority;
import com.gaurav.nextbillion.dto.OrderRequest;
import com.gaurav.nextbillion.dto.VehicleRequest;
import com.gaurav.nextbillion.dto.nb.*;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.*;

@Service
public class OptimizationService {

    private final NextBillionClient client;
    private final RouteTransformationService routeTransformationService;

    private final Map<String, List<JobIdToPriority>> priorityJobsById = new HashMap<>();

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

    public OptimizationService(NextBillionClient client, RouteTransformationService routeTransformationService) {
        this.client = client;
        this.routeTransformationService = routeTransformationService;
    }

    /**
     * Main entry: build NBOptimizeRequest and send it.
     * Returns Mono of the acknowledgement or error.
     */
    public Mono<NBOptimizationInitialResponse> optimizeRoutes(
        List<OrderRequest> orders,
        List<VehicleRequest> vehicles,
        boolean sequenceStrictlyByPriority) {
        List<String> locations = new ArrayList<>();

        List<NBJob> nbJobs = new ArrayList<>();
        for (int i = 0; i < orders.size(); i++) {
            OrderRequest o = orders.get(i);
            String latlng = o.getLatitude() + "," + o.getLongitude();
            locations.add(latlng);

            Integer mappedPriority = mapPriority(o.getPriority());
            int service = (o.getServiceSeconds() != null) ? o.getServiceSeconds() : 0;

            NBJob job = new NBJob(o.getId(), i, service, mappedPriority, "Order " + o.getId(), o.getType());
            nbJobs.add(job);
        }

        List<NBVehicle> nbVehicles = new ArrayList<>();
        for (VehicleRequest v : vehicles) {
            String latlng = v.getStartLat() + "," + v.getStartLng();

            int startIdx = 0;
            if (!locations.contains(latlng)) {
                locations.add(latlng);
                startIdx = locations.indexOf(latlng);
            }
            NBVehicle nbv = new NBVehicle(v.getId(), startIdx);
            nbVehicles.add(nbv);
        }

        NBLocation nbLocation = new NBLocation(locations, 1);

        List<NBRelation> relations = new ArrayList<>();
        if (sequenceStrictlyByPriority) {
            List<NBJob> sortedJobsByPriority = nbJobs.stream()
                .sorted(Comparator.comparingInt(NBJob::getPriority).reversed())
                .toList();
            relations.add(new NBRelation("in_direct_sequence", sortedJobsByPriority));
        }
        NBOptimizeRequest nbReq = new NBOptimizeRequest();
        nbReq.setLocations(nbLocation);
        nbReq.setJobs(nbJobs);
        nbReq.setVehicles(nbVehicles);
        nbReq.setRelations(relations);

        System.out.println("Priorities: " + priorityJobsById);
        return client.submitOptimization(nbReq)
            .doOnSuccess(response ->
                priorityJobsById.put(
                    response.getId(),
                    nbReq.getJobs()
                        .stream()
                        .map(job -> new JobIdToPriority(job.getId(), job.getPriority()))
                        .sorted(Comparator.comparingInt(JobIdToPriority::getPriority).reversed())
                        .toList()));
    }

    public Mono<CustomRouteResponse> getResult(String taskId) {
        return client.retrieveResult(taskId)
            .map(result -> routeTransformationService.transform(
                result,
                priorityJobsById.get(taskId)));

    }

    /**
     * Translate user-provided priority into a numeric priority recognized by NB.
     */
    private Integer mapPriority(String priorityRaw) {
        if (priorityRaw == null) return DEFAULT_PRIORITY;

        String trimmed = priorityRaw.trim().toUpperCase();
        // first handle common strings
        if (PRIORITY_MAP.containsKey(trimmed)) {
            return PRIORITY_MAP.get(trimmed);
        }

        try {
            int val = Integer.parseInt(trimmed);
            if (val <= 0) {
                return DEFAULT_PRIORITY;
            }
            return Math.min(val, 100);
        } catch (NumberFormatException e) {
            return DEFAULT_PRIORITY;
        }
    }
}
