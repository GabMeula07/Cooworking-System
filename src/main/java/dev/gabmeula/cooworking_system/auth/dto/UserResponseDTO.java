package dev.gabmeula.cooworking_system.auth.dto;

import java.util.UUID;

public record UserResponseDTO(
        UUID id,
        String name,
        String email,
        String organizationName
        ) {

}
