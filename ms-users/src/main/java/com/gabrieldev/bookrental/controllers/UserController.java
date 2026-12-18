package com.gabrieldev.bookrental.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.gabrieldev.bookrental.dtos.UserAuthResponseDTO;
import com.gabrieldev.bookrental.dtos.UserRequestDTO;
import com.gabrieldev.bookrental.dtos.UserResponseDTO;
import com.gabrieldev.bookrental.services.IUserService;

@RestController
//@RequestMapping("/api/v1.0/users")
@RequestMapping
public class UserController {
	
	final private IUserService userService;
	
	@Autowired
	private ObjectMapper objectMapper;
	
	public UserController(IUserService service) {
		this.userService=service;
	}
	
	@GetMapping
	public ResponseEntity<List<UserResponseDTO>> list(){
		return ResponseEntity.status(200).body(userService.findAllUsers());
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<UserResponseDTO> listById(@PathVariable Integer id){
		Optional<UserResponseDTO> userFound=userService.findUserById(id);
		if(userFound.isPresent()) {
			return ResponseEntity.ok(userFound.orElseThrow());
		}
		return ResponseEntity.notFound().build();
	}
	
	@GetMapping("/byUsername/{username}")
	public ResponseEntity<UserAuthResponseDTO> getUserByUsername(@PathVariable String username){
		Optional<UserAuthResponseDTO> userFound=userService.findUserByUsername(username);
		if(userFound.isPresent()) {
			return ResponseEntity.ok(userFound.orElseThrow());
		}
		return ResponseEntity.notFound().build();
	}
	
	@PostMapping()
	public ResponseEntity<ObjectNode> createUser(@RequestBody UserRequestDTO userRequest){
		
		UserResponseDTO userResponse=userService.save(null,userRequest);
		ObjectNode jsonRespuesta= objectMapper.createObjectNode();
		jsonRespuesta.set("datos",objectMapper.valueToTree(userResponse));
		jsonRespuesta.put("mensaje", "Usuario creado exitosamente");
		jsonRespuesta.put("estado", "OK");
		return ResponseEntity.status(HttpStatus.CREATED).body(jsonRespuesta);
		
		
	}
	
	
	@PutMapping("/{id}")
	public ResponseEntity<ObjectNode> updateUser(@PathVariable Integer id , @RequestBody UserRequestDTO userRequest){
		Optional<UserResponseDTO> optUserRespuesta=userService.findUserById(id);
		if(optUserRespuesta.isPresent()) {
			UserResponseDTO userResponse=userService.save(id,userRequest);
			ObjectNode jsonRespuesta = objectMapper.createObjectNode();
			jsonRespuesta.put("mensaje", String.format("Usuario con id %s se ha editado con éxito",id));
			jsonRespuesta.put("estado", "OK");
			jsonRespuesta.set("datos", objectMapper.valueToTree(userResponse));
			return ResponseEntity.status(HttpStatus.CREATED).body(jsonRespuesta);
		}
		return ResponseEntity.notFound().build();
		
	}
	
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ObjectNode> deleteUser(@PathVariable Integer id){
		
		ObjectNode jsonRespuesta = objectMapper.createObjectNode();
		jsonRespuesta.put("mensaje", String.format("Usuario con id %s eliminado con éxito",id));
		jsonRespuesta.put("estado", "OK");
		if(userService.deleteUserById(id)) {
			return ResponseEntity.status(HttpStatus.OK).body(jsonRespuesta);
		}
		return ResponseEntity.notFound().build();
	}
	
	

}
