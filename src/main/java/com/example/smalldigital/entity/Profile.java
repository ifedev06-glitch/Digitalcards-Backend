package com.example.smalldigital.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "profiles",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"organization_id", "slug"})
        }
)
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String role;
    private String instagramUrl;
    private String linkedinUrl;
    private String about;
    @Column(unique = true)
    private String slug; // URL-friendly
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id", nullable = false)
    private Organization organization;

    private String twitterUrl;
    private String youtubeUrl;
    private String tiktokUrl;
    private String whatsappUrl;

    private String phoneNumber;
    private String email;
    private String websiteUrl;
    private String profilePictureUrl;



}

