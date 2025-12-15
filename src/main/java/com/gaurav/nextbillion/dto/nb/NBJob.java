package com.gaurav.nextbillion.dto.nb;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NBJob {
    private String id;
    private int location_index;
    private int service; // seconds
    private Integer priority; // numeric priority accepted by API
    private String description;
    private String type;
}
