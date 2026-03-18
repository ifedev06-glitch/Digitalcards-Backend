package com.example.smalldigital.model;

import lombok.Data;

@Data
public class CreateOrganizationRequest {

    private String name;
    private String slug;
    private String adminEmail;
    private String adminPassword;


}
