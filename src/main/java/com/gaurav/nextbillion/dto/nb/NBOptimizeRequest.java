package com.gaurav.nextbillion.dto.nb;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NBOptimizeRequest {
    private NBLocation locations;
    private List<NBJob> jobs;
    private List<NBVehicle> vehicles;
    private List<NBRelation> relations;
}
