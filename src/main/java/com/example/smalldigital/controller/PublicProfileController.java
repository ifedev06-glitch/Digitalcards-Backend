package com.example.smalldigital.controller;


import com.example.smalldigital.model.ProfileResponse;
import com.example.smalldigital.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public")
@RequiredArgsConstructor
public class PublicProfileController {


    private final ProfileService profileService;

    @GetMapping("/{orgSlug}/{profileSlug}")
    public ResponseEntity<ProfileResponse> getPublicProfile(
            @PathVariable String orgSlug,
            @PathVariable String profileSlug
    ) {
        ProfileResponse profile = profileService.getProfileByOrgAndSlug(orgSlug, profileSlug);
        return ResponseEntity.ok(profile);
    }

}
