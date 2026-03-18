package com.example.smalldigital.controller;

import com.example.smalldigital.model.CreateOrganizationRequest;
import com.example.smalldigital.model.OrganizationResponse;
import com.example.smalldigital.service.OrganizationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class OrganizationController {

    private final OrganizationService organizationService;

    @PostMapping("admin/organizations")
    public ResponseEntity<OrganizationResponse> createOrganization(@RequestBody CreateOrganizationRequest request) {
        OrganizationResponse response = organizationService.createOrganizationWithAdmin(request);
        return ResponseEntity.ok(response);
    }

}
