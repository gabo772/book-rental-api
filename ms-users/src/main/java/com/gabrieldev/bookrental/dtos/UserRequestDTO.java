package com.gabrieldev.bookrental.dtos;



public record UserRequestDTO(
		String username,
		String password,
		String name,
		String email,
		Integer roleId
			
		) {

}

