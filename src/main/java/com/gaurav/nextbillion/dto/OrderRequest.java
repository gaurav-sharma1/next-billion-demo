package com.gaurav.nextbillion.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequest {
    private String id;           // your order id
    private double latitude;
    private double longitude;
    private Integer serviceSeconds; // service time in seconds
    private String priority;     // HIGH, MEDIUM, LOW or numeric in string
    private String type;


}
