package com.example.smalldigital.model;

import lombok.Data;

@Data
public class AuthResponse {

    private String token;
    private String email;
    private String organizationSlug;

}
