package com.gabrieldev.bookrental.services;

import java.util.List;
import java.util.Optional;

import com.gabrieldev.bookrental.dtos.UserAuthResponseDTO;
import com.gabrieldev.bookrental.dtos.UserRequestDTO;
import com.gabrieldev.bookrental.dtos.UserResponseDTO;
import com.gabrieldev.bookrental.entities.User;

public interface IUserService {
	
	List<UserResponseDTO> findAllUsers();
	
	Optional<UserResponseDTO> findUserById(Integer id);
	
	UserResponseDTO save(Integer id,UserRequestDTO user);
	
	boolean deleteUserById(Integer id);
	
	Optional<UserAuthResponseDTO> findUserByUsername(String username);
	
	

}
