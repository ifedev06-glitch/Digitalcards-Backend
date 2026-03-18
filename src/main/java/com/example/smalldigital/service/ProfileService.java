package com.example.smalldigital.service;

import com.example.smalldigital.entity.Organization;
import com.example.smalldigital.entity.Profile;
import com.example.smalldigital.model.CreateProfileRequest;
import com.example.smalldigital.model.ProfileResponse;
import com.example.smalldigital.model.UpdateProfileRequest;
import com.example.smalldigital.repo.OrganizationRepository;
import com.example.smalldigital.repo.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProfileService {

    @Value("${app.base-url}")
    private String baseUrl;

    private final ProfileRepository profileRepository;
    private final OrganizationRepository organizationRepository;

    // -------------------- CREATE --------------------
    public ProfileResponse createProfile(String orgSlug, CreateProfileRequest request) {
        Organization org = organizationRepository.findBySlug(orgSlug)
                .orElseThrow(() -> new RuntimeException("Organization not found"));

        Profile profile = Profile.builder()
                .name(request.getName())
                .role(request.getRole())
                .about(request.getAbout())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .instagramUrl(normalizeUrl(request.getInstagramUrl()))
                .linkedinUrl(normalizeUrl(request.getLinkedinUrl()))
                .twitterUrl(normalizeUrl(request.getTwitterUrl()))
                .tiktokUrl(normalizeUrl(request.getTiktokUrl()))
                .youtubeUrl(normalizeUrl(request.getYoutubeUrl()))
                .whatsappUrl(normalizeUrl(request.getWhatsappUrl()))
                .websiteUrl(normalizeUrl(request.getWebsiteUrl()))
                .profilePictureUrl(request.getProfilePictureUrl())
                .slug(generateSlug(request.getName()))
                .organization(org)
                .build();

        Profile saved = profileRepository.save(profile);
        return mapToResponse(saved);
    }

    // -------------------- NORMALIZE URL --------------------
    private String normalizeUrl(String url) {
        if (url == null || url.isBlank()) return url;
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            return "https://" + url;
        }
        return url;
    }

    // -------------------- GET ALL --------------------
    public List<ProfileResponse> getAllProfiles(String orgSlug) {
        List<Profile> profiles = profileRepository.findByOrganization_Slug(orgSlug);
        return profiles.stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    // -------------------- GET BY ID --------------------
    public ProfileResponse getProfileById(String orgSlug, Long profileId) {
        Profile profile = profileRepository.findById(profileId)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
        if (!profile.getOrganization().getSlug().equals(orgSlug)) {
            throw new RuntimeException("Profile does not belong to organization");
        }
        return mapToResponse(profile);
    }

    // -------------------- UPDATE --------------------
    public ProfileResponse updateProfile(String orgSlug, Long profileId, UpdateProfileRequest request) {
        Profile profile = profileRepository.findById(profileId)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        if (!profile.getOrganization().getSlug().equals(orgSlug)) {
            throw new RuntimeException("Profile does not belong to organization");
        }

        if (request.getName() != null) profile.setName(request.getName());
        if (request.getRole() != null) profile.setRole(request.getRole());
        if (request.getInstagramUrl() != null) profile.setInstagramUrl(request.getInstagramUrl());
        if (request.getLinkedinUrl() != null) profile.setLinkedinUrl(request.getLinkedinUrl());
        if (request.getAbout() != null) profile.setAbout(request.getAbout());

        Profile updated = profileRepository.save(profile);
        return mapToResponse(updated);
    }

    // -------------------- DELETE --------------------
    public void deleteProfile(String orgSlug, Long profileId) {
        Profile profile = profileRepository.findById(profileId)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
        if (!profile.getOrganization().getSlug().equals(orgSlug)) {
            throw new RuntimeException("Profile does not belong to organization");
        }
        profileRepository.delete(profile);
    }

    // -------------------- PUBLIC GET --------------------
    public ProfileResponse getProfileByOrgAndSlug(String orgSlug, String profileSlug) {
        Profile profile = profileRepository.findByOrganization_SlugAndSlug(orgSlug, profileSlug)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
        return mapToResponse(profile);
    }

    // -------------------- UTILS --------------------
    private ProfileResponse mapToResponse(Profile profile) {
        String publicUrl = baseUrl + "/public/"
                + profile.getOrganization().getSlug() + "/"
                + profile.getSlug();

        return ProfileResponse.builder()
                .id(profile.getId())
                .organizationName(profile.getOrganization().getName())
                .organizationSlug(profile.getOrganization().getSlug())
                .name(profile.getName())
                .role(profile.getRole())
                .about(profile.getAbout())
                .email(profile.getEmail())
                .phoneNumber(profile.getPhoneNumber())
                .instagramUrl(profile.getInstagramUrl())
                .linkedinUrl(profile.getLinkedinUrl())
                .twitterUrl(profile.getTwitterUrl())
                .tiktokUrl(profile.getTiktokUrl())
                .youtubeUrl(profile.getYoutubeUrl())
                .whatsappUrl(profile.getWhatsappUrl())
                .websiteUrl(profile.getWebsiteUrl())
                .profilePictureUrl(profile.getProfilePictureUrl())
                .slug(profile.getSlug())
                .publicUrl(publicUrl)
                .build();
    }

    private String generateSlug(String name) {
        String base = name.toLowerCase()
                .trim()
                .replaceAll("[^a-z0-9\\s-]", "")
                .replaceAll("\\s+", "-");

        // Make sure it's unique
        String slug = base;
        int count = 1;
        while (profileRepository.existsBySlug(slug)) {
            slug = base + "-" + count;
            count++;
        }
        return slug;
    }


}
