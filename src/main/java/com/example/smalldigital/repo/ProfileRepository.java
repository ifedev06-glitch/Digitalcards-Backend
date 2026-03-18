package com.example.smalldigital.repo;

import com.example.smalldigital.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long> {

    List<Profile> findByOrganization_Slug(String orgSlug);

    Optional<Profile> findByOrganization_SlugAndSlug(String orgSlug, String slug);

    boolean existsBySlug(String slug);
}

