package com.gaurav.nextbillion.dto;

import lombok.Data;

@Data
public class Transporter {

    private String id;

    private User user;

    private boolean is_available;
    private boolean status;

    private String insurance;
    private String license;

    private String created;
    private String updated;

    @Data
    public static class User {
        private String id;
        private String email;
        private String first_name;
        private String last_name;
        private String phone;
    }
}
