package com.servicehub.servicehubapi.controller;

import com.servicehub.servicehubapi.dto.UserRequestDTO;
import com.servicehub.servicehubapi.dto.UserResponseDTO;
import com.servicehub.servicehubapi.model.User;
import com.servicehub.servicehubapi.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Tag(
        name = "Usuários",
        description = "Operações relacionadas aos usuários"
)
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(
            summary = "Criar usuário",
            description = "Cadastra um novo usuário no sistema"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Usuário cadastrado com sucesso"
    )
    @PostMapping
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<UserResponseDTO> create(
            @Valid @RequestBody UserRequestDTO userRequest
    ) {
        User user = new User();

        user.setFullName(userRequest.getFullName());
        user.setEmail(userRequest.getEmail());
        user.setPasswordHash(userRequest.getPassword());
        user.setRole(
                userRequest.getRole() == null
                        ? "CLIENT"
                        : userRequest.getRole().trim().toUpperCase()
        );
        user.setPhone(userRequest.getPhone());
        user.setBio(userRequest.getBio());
        user.setAvatarUrl(userRequest.getAvatarUrl());
        user.setActive(true);

        User savedUser = userService.save(user);

        UserResponseDTO response = convertToDTO(savedUser);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @Operation(
            summary = "Listar usuários",
            description = "Retorna todos os usuários cadastrados"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Usuários encontrados com sucesso"
    )
    @GetMapping
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public List<UserResponseDTO> findAll() {
        return userService.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Operation(
            summary = "Buscar usuário por ID",
            description = "Retorna um usuário específico pelo seu ID"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Usuário encontrado com sucesso"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Usuário não encontrado"
    )
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<UserResponseDTO> findById(
            @PathVariable Long id
    ) {
        return userService.findById(id)
                .map(this::convertToDTO)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Atualizar usuário",
            description = "Atualiza os dados de um usuário existente"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Usuário atualizado com sucesso"
    )
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody UserRequestDTO userRequest
    ) {
        User user = new User();

        user.setFullName(userRequest.getFullName());
        user.setEmail(userRequest.getEmail());
        user.setPasswordHash(userRequest.getPassword());
        user.setRole(userRequest.getRole());
        user.setPhone(userRequest.getPhone());
        user.setBio(userRequest.getBio());
        user.setAvatarUrl(userRequest.getAvatarUrl());

        if (userService.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        User updatedUser = userService.update(id, user);

        return ResponseEntity.ok(convertToDTO(updatedUser));
    }

    @Operation(
            summary = "Excluir usuário",
            description = "Remove um usuário pelo seu ID"
    )
    @ApiResponse(
            responseCode = "204",
            description = "Usuário excluído com sucesso"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Usuário não encontrado"
    )
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {
        if (userService.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        userService.delete(id);

        return ResponseEntity.noContent().build();
    }

    private UserResponseDTO convertToDTO(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole(),
                user.getPhone(),
                user.getBio(),
                user.getAvatarUrl(),
                user.getActive(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
}