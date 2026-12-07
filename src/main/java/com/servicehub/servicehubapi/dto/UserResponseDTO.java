
package com.servicehub.servicehubapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

@Schema(description = "Dados públicos do usuário")
public class UserResponseDTO {

    @Schema(description = "Identificador do usuário", example = "1")
    private Long id;

    @Schema(description = "Nome completo do usuário", example = "João Felipe")
    private String fullName;

    @Schema(description = "E-mail do usuário", example = "joao@email.com")
    private String email;

    @Schema(description = "Perfil do usuário", example = "PROVIDER")
    private String role;

    @Schema(description = "Telefone do usuário")
    private String phone;

    @Schema(description = "Biografia do usuário")
    private String bio;

    @Schema(description = "URL da imagem de perfil")
    private String avatarUrl;

    @Schema(description = "Indica se o usuário está ativo")
    private Boolean active;

    @Schema(description = "Data de criação do usuário")
    private LocalDateTime createdAt;

    @Schema(description = "Data da última atualização do usuário")
    private LocalDateTime updatedAt;

    public UserResponseDTO() {
    }

    public UserResponseDTO(
            Long id,
            String fullName,
            String email,
            String role,
            String phone,
            String bio,
            String avatarUrl,
            Boolean active,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.role = role;
        this.phone = phone;
        this.bio = bio;
        this.avatarUrl = avatarUrl;
        this.active = active;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public String getPhone() {
        return phone;
    }

    public String getBio() {
        return bio;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public Boolean getActive() {
        return active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
