package com.gaurav.nextbillion.dto.nb;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NBRelation {
    private String type;
    List<NBJob> steps;
}
