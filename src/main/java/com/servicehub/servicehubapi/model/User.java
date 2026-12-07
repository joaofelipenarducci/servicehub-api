
package com.servicehub.servicehubapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único do usuário", example = "1")
    private Long id;

    @NotBlank(message = "O nome completo é obrigatório")
    @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
    @Column(name = "full_name", nullable = false, length = 100)
    @Schema(description = "Nome completo do usuário", example = "João Felipe")
    private String fullName;

    @NotBlank(message = "O e-mail é obrigatório")
    @Email(message = "O e-mail informado é inválido")
    @Size(max = 255, message = "O e-mail deve ter no máximo 255 caracteres")
    @Column(nullable = false, unique = true, length = 255)
    @Schema(description = "E-mail do usuário", example = "joao@email.com")
    private String email;

    @NotBlank(message = "A senha é obrigatória")
    @Size(min = 8, max = 255, message = "A senha deve ter entre 8 e 255 caracteres")
    @Column(name = "password_hash", nullable = false, length = 255)
    @Schema(description = "Senha criptografada do usuário")
    private String passwordHash;

    @NotBlank(message = "O perfil é obrigatório")
    @Column(name = "role", nullable = false, length = 20)
    @Schema(description = "Perfil do usuário", example = "PROVIDER")
    private String role = "CLIENT";

    @Size(max = 20, message = "O telefone deve ter no máximo 20 caracteres")
    @Column(length = 20)
    @Schema(description = "Telefone do usuário", example = "(62) 99999-9999")
    private String phone;

    @Size(max = 2000, message = "A biografia deve ter no máximo 2000 caracteres")
    @Column(columnDefinition = "TEXT")
    @Schema(description = "Biografia do usuário")
    private String bio;

    @Size(max = 500, message = "A URL do avatar deve ter no máximo 500 caracteres")
    @Column(name = "avatar_url", length = 500)
    @Schema(description = "URL da imagem de perfil")
    private String avatarUrl;

    @Column(name = "is_active")
    @Schema(description = "Indica se a conta está ativa", example = "true")
    private Boolean active;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
