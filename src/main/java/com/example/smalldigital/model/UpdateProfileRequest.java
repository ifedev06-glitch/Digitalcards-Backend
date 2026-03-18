package com.example.smalldigital.model;

import lombok.Data;

@Data
public class UpdateProfileRequest {

    private String name;
    private String role;
    private String instagramUrl;
    private String linkedinUrl;
    private String about;

}
