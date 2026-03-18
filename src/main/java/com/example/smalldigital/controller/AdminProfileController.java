package com.example.smalldigital.controller;

import com.example.smalldigital.model.CreateProfileRequest;
import com.example.smalldigital.model.ProfileResponse;
import com.example.smalldigital.model.UpdateProfileRequest;
import com.example.smalldigital.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/{orgSlug}/profiles")
public class AdminProfileController {

    private final ProfileService profileService;

    // CREATE profile
    @PostMapping
    public ResponseEntity<ProfileResponse> createProfile(
            @PathVariable String orgSlug,
            @RequestBody CreateProfileRequest request
    ) {
        ProfileResponse profile = profileService.createProfile(orgSlug, request);
        return ResponseEntity.ok(profile);
    }

    // GET all profiles
    @GetMapping
    public ResponseEntity<List<ProfileResponse>> getAllProfiles(
            @PathVariable String orgSlug
    ) {
        List<ProfileResponse> profiles = profileService.getAllProfiles(orgSlug);
        return ResponseEntity.ok(profiles);
    }

    // GET profile by ID
    @GetMapping("/{profileId}")
    public ResponseEntity<ProfileResponse> getProfile(
            @PathVariable String orgSlug,
            @PathVariable Long profileId
    ) {
        ProfileResponse profile = profileService.getProfileById(orgSlug, profileId);
        return ResponseEntity.ok(profile);
    }

    // UPDATE profile
    @PutMapping("/{profileId}")
    public ResponseEntity<ProfileResponse> updateProfile(
            @PathVariable String orgSlug,
            @PathVariable Long profileId,
            @RequestBody UpdateProfileRequest request
    ) {
        ProfileResponse profile = profileService.updateProfile(orgSlug, profileId, request);
        return ResponseEntity.ok(profile);
    }

    // DELETE profile
    @DeleteMapping("/{profileId}")
    public ResponseEntity<Void> deleteProfile(
            @PathVariable String orgSlug,
            @PathVariable Long profileId
    ) {
        profileService.deleteProfile(orgSlug, profileId);
        return ResponseEntity.noContent().build();
    }

}
