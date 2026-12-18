package com.gabrieldev.bookrental.dtos;

public record UserResponseDTO(
			Integer id,
			String username,
			String name,
			String email,
			String role
		) {

}
