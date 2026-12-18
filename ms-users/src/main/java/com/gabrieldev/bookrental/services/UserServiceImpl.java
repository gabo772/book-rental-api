package com.gabrieldev.bookrental.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gabrieldev.bookrental.dtos.UserAuthResponseDTO;
import com.gabrieldev.bookrental.dtos.UserRequestDTO;
import com.gabrieldev.bookrental.dtos.UserResponseDTO;
import com.gabrieldev.bookrental.entities.Role;
import com.gabrieldev.bookrental.entities.User;
import com.gabrieldev.bookrental.repositories.RoleRepository;
import com.gabrieldev.bookrental.repositories.UserRepository;
import com.gabrieldev.bookrental.utils.mappers.UserMapper;

@Service
public class UserServiceImpl implements IUserService{
	
	private final UserRepository userRepo;
	private final RoleRepository roleRepo;
	private final PasswordEncoder passwordEncoder;
	
	public UserServiceImpl(UserRepository userRepository,RoleRepository roleRepository,PasswordEncoder passEncoder) {
		this.userRepo=userRepository;
		this.roleRepo=roleRepository;
		this.passwordEncoder=passEncoder;
	}
	
	

	@Override
	@Transactional(readOnly = true)
	public List<UserResponseDTO> findAllUsers() {
		// TODO Auto-generated method stub
		return userRepo.findAll().stream().map(UserMapper::toUserResponseDTO).collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<UserResponseDTO> findUserById(Integer id) {
		try {
			Optional<User> userOpt=userRepo.findById(id);
			return Optional.of(UserMapper.toUserResponseDTO(userOpt.orElse(null))) ;
		}catch(NullPointerException e) {
			return Optional.empty();
		}
		
	}


	@Override
	@Transactional
	public UserResponseDTO save(Integer id,UserRequestDTO user) {
		String passwordHashed = passwordEncoder.encode(user.password());
		User userEntity = new User();
		if(id!=null) {
			userEntity.setId(id);
		}
		userEntity.setUsername(user.username());
		userEntity.setPasswordHash(passwordHashed);
		userEntity.setName(user.name());
		userEntity.setEmail(user.email());
		Optional<Role> role = roleRepo.findById(user.roleId());
		userEntity.setRole(role.orElseThrow());
		
		// TODO Auto-generated method stub
		return UserMapper.toUserResponseDTO(userRepo.save(userEntity));
	}



	@Override
	@Transactional
	public boolean deleteUserById(Integer id) {
		// TODO Auto-generated method stub
		boolean isUserFound=false;
		Optional<UserResponseDTO> userOpt=this.findUserById(id);
		if(userOpt.isPresent()) {
			isUserFound=true;
			userRepo.deleteById(id);	
		}
		return isUserFound;
		
	}



	@Override
	public Optional<UserAuthResponseDTO> findUserByUsername(String username) {
		// TODO Auto-generated method stub
		
		try {
			Optional<User> userOpt=userRepo.findByUsername(username);
			return Optional.of(UserMapper.toUserAuthResponseDTO(userOpt.orElse(null))) ;
		}catch(NullPointerException e) {
			return Optional.empty();
		}
	}

}
