package dev.gabmeula.cooworking_system.auth.dto;

public record RegisterRequestDTO(
        String name,
        String email,
        String password,
        String orgName) {

}
