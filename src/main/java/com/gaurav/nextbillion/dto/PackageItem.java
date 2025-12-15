package com.gaurav.nextbillion.dto;

import lombok.Data;

import java.util.List;

@Data
public class PackageItem {

    private String id;
    private String rid;
    private String type;
    private String phone;
    private String status;

    private String barcode;
    private String barcodes;

    private String full_name;

    private boolean signature;
    private boolean refrigerate;
    private boolean controlled_substance;

    private String pact_id;
    private String package_id;

    private String to_address;
    private String from_address;
    private String delivery_date;

    private double expected_miles;
    private int package_count;

    private List<String> label_barcodes;

    private TermsCondition terms_condition;

    private String special_instructions;

    @Data
    public static class TermsCondition {
        private boolean terms;
    }
}