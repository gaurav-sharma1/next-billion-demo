package com.gaurav.nextbillion.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OptimizePayloadRequest {
    private List<OrderRequest> orders;
    private List<VehicleRequest> vehicles;
    private boolean sequenceStrictlyByPriority;
}