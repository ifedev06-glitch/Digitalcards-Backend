package com.example.smalldigital.model;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProfileResponse {

    private Long id;
    private String organizationName;
    private String organizationSlug;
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
    private String slug;
    private String publicUrl;

}
