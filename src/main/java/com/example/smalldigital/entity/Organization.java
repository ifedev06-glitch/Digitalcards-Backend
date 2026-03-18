package com.example.smalldigital.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "organizations")

public class Organization {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true, nullable = false)
    private String slug;

    // One organization has one user
    @OneToOne(mappedBy = "organization", cascade = CascadeType.ALL)
    private User user;

    // One organization has many profiles
    @OneToMany(mappedBy = "organization", cascade = CascadeType.ALL)
    private List<Profile> profiles;
}
