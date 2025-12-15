package com.gaurav.nextbillion.dto.nb;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NBLocation {
    // NextBillion uses index-based locations; we will send lat,lng strings in "lat,lng" format
    private List<String> location;
    private Integer id;
}
