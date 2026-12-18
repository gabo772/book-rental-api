package com.gabrieldev.ms_auth.dtos;

public record UserAuthResponseDTO(
        int id,
        String username,
        String password,
        String email,
        String role
) {}
