
package com.servicehub.servicehubapi.controller;

import com.servicehub.servicehubapi.dto.LoginRequestDTO;
import com.servicehub.servicehubapi.dto.LoginResponseDTO;
import com.servicehub.servicehubapi.dto.UserRequestDTO;
import com.servicehub.servicehubapi.dto.UserResponseDTO;
import com.servicehub.servicehubapi.model.User;
import com.servicehub.servicehubapi.repository.UserRepository;
import com.servicehub.servicehubapi.security.JwtService;
import com.servicehub.servicehubapi.service.UserService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final UserService userService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(
            UserService userService,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(
            @Valid @RequestBody UserRequestDTO request
    ) {
        String email = request.getEmail().trim().toLowerCase();

        if (userRepository.existsByEmail(email)) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("E-mail já cadastrado.");
        }

        String role = request.getRole() == null
                ? "CLIENT"
                : request.getRole().trim().toUpperCase();

        if (!role.equals("CLIENT") && !role.equals("PROVIDER")) {
            return ResponseEntity.badRequest()
                    .body("Perfil inválido.");
        }

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(email);
        user.setPasswordHash(request.getPassword());
        user.setRole(role);
        user.setPhone(request.getPhone());
        user.setBio(request.getBio());
        user.setAvatarUrl(request.getAvatarUrl());
        user.setActive(true);

        User savedUser = userService.save(user);

        UserResponseDTO response = new UserResponseDTO(
                savedUser.getId(),
                savedUser.getFullName(),
                savedUser.getEmail(),
                savedUser.getRole(),
                savedUser.getPhone(),
                savedUser.getBio(),
                savedUser.getAvatarUrl(),
                savedUser.getActive(),
                savedUser.getCreatedAt(),
                savedUser.getUpdatedAt()
        );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @Valid @RequestBody LoginRequestDTO request
    ) {
        String email = request.email().trim().toLowerCase();

        User user = userRepository.findByEmail(email).orElse(null);

        if (user == null
                || !passwordEncoder.matches(
                request.password(),
                user.getPasswordHash()
        )
                || !Boolean.TRUE.equals(user.getActive())) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("E-mail ou senha inválidos.");
        }

        String token = jwtService.generateToken(
                user.getEmail(),
                user.getRole()
        );

        return ResponseEntity.ok(
                new LoginResponseDTO(token, "Bearer")
        );
    }
}
