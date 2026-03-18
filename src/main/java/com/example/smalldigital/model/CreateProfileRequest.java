package com.example.smalldigital.model;

import lombok.Data;

@Data
public class CreateProfileRequest {

    private String name;
    private String role;
    private String instagramUrl;
    private String linkedinUrl;
    private String twitterUrl;
    private String youtubeUrl;
    private String tiktokUrl;
    private String whatsappUrl;
    private String phoneNumber;
    private String email;
    private String websiteUrl;
    private String profilePictureUrl;
    private String about;

}
