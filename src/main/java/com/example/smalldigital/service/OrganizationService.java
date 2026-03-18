package com.example.smalldigital.service;

import com.example.smalldigital.entity.User;
import com.example.smalldigital.entity.Organization;
import com.example.smalldigital.model.CreateOrganizationRequest;
import com.example.smalldigital.model.OrganizationResponse;
import com.example.smalldigital.repo.UserRepository;
import com.example.smalldigital.repo.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public OrganizationResponse createOrganizationWithAdmin(CreateOrganizationRequest request) {
        // Check if org slug already exists
        if (organizationRepository.findBySlug(request.getSlug()).isPresent()) {
            throw new RuntimeException("Organization slug already exists");
        }
        // Create Organization
        Organization org = Organization.builder()
                .name(request.getName())
                .slug(request.getSlug())
                .build();
        Organization savedOrg = organizationRepository.save(org);
        // Create User and link to org
        User user = User.builder()
                .email(request.getAdminEmail())
                .password(passwordEncoder.encode(request.getAdminPassword()))
                .organization(savedOrg)
                .build();

        userRepository.save(user);

        // Link user to org
        savedOrg.setUser(user);
        organizationRepository.save(savedOrg);

        return OrganizationResponse.builder()
                .id(savedOrg.getId())
                .name(savedOrg.getName())
                .slug(savedOrg.getSlug())
                .adminEmail(user.getEmail())
                .build();
    }




}
