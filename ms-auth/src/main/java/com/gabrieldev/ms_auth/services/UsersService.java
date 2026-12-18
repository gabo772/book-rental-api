package com.gabrieldev.ms_auth.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.gabrieldev.ms_auth.clients.UserFeignClient;
import com.gabrieldev.ms_auth.dtos.UserAuthResponseDTO;

@Service
public class UsersService implements UserDetailsService {
	
	private final UserFeignClient userFeignClient;

    public UsersService(UserFeignClient userFeignClient) {
        this.userFeignClient = userFeignClient;
    }

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		UserAuthResponseDTO user = findByUsername(username);
		GrantedAuthority rol = new SimpleGrantedAuthority(user.role());
		List<GrantedAuthority> roles = new ArrayList<>();
		roles.add(rol);
		return new User(user.username(),user.password(),true,true,true,true,roles);
	}
	
	 public UserAuthResponseDTO findByUsername(String username) {
	        return userFeignClient.findByUsername(username);
	 }

}
