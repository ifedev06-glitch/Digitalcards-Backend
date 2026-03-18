package com.example.smalldigital.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "admins")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;

    private String password; // store hashed

    // User belongs to one organization
    @OneToOne
    @JoinColumn(name = "organization_id", nullable = false)
    private Organization organization;
}
