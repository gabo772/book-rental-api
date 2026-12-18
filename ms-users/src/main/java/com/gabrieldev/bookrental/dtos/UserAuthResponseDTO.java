package com.gabrieldev.bookrental.dtos;

public record UserAuthResponseDTO(
        int id,
        String username,
        String password,
        String email,
        String role
) {}
