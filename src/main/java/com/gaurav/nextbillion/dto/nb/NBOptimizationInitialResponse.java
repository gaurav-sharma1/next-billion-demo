package com.gaurav.nextbillion.dto.nb;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NBOptimizationInitialResponse {
    private String id;
    private String message;
    private String status;
}
