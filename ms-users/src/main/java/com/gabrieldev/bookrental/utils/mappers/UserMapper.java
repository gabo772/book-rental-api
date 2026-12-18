package com.gabrieldev.bookrental.utils.mappers;

import com.gabrieldev.bookrental.dtos.UserAuthResponseDTO;
import com.gabrieldev.bookrental.dtos.UserResponseDTO;
import com.gabrieldev.bookrental.entities.User;

public class UserMapper {
	
	
	public static UserResponseDTO toUserResponseDTO(User user) {
		
			return new UserResponseDTO(
					user.getId(),
					user.getUsername(),
					user.getName(),
					user.getEmail(),
					user.getRole().getDescription()
				);
		
		
	}
	
	public static UserAuthResponseDTO toUserAuthResponseDTO(User user) {
		
		return new UserAuthResponseDTO(
				user.getId(),
				user.getUsername(),
				user.getPasswordHash(),
				user.getEmail(),
				user.getRole().getDescription()
			);
	
	
}

}
