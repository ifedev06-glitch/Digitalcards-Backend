package com.example.smalldigital.service;


import com.example.smalldigital.entity.User;
import com.example.smalldigital.model.LoginRequest;
import com.example.smalldigital.model.LoginResponse;
import com.example.smalldigital.repo.UserRepository;
import com.example.smalldigital.utils.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtService.generateToken(
                org.springframework.security.core.userdetails.User
                        .builder()
                        .username(user.getEmail())
                        .password(user.getPassword())
                        .authorities("ROLE_ADMIN")
                        .build()
        );

        return LoginResponse.builder()
                .token(token)
                .email(user.getEmail())
                .organizationSlug(user.getOrganization().getSlug())
                .build();
    }


}
