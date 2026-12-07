
package com.servicehub.servicehubapi.dto;

public record LoginResponseDTO(
        String accessToken,
        String tokenType
) {
}
