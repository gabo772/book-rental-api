package com.gabrieldev.ms_auth.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.gabrieldev.ms_auth.dtos.UserAuthResponseDTO;

@FeignClient(name = "ms-users")
public interface UserFeignClient {
	
	@GetMapping("/byUsername/{username}")
    UserAuthResponseDTO findByUsername(@PathVariable String username);

}
