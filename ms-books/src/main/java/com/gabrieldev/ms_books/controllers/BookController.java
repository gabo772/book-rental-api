package com.gabrieldev.ms_books.controllers;

import java.util.List;

import org.apache.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.gabrieldev.ms_books.dtos.BookResponseDTO;
import com.gabrieldev.ms_books.services.IBookService;

@RestController
@RequestMapping
public class BookController {
	
	@Autowired
	private ObjectMapper objectMapper;
	
	private final IBookService bookService;
	
	public BookController(IBookService bookService) {
		this.bookService=bookService;
		
	}
	
	@GetMapping
	public ResponseEntity<List<BookResponseDTO>> listAllBooks(){
		return ResponseEntity.status(HttpStatus.SC_OK).body(bookService.listAllBooks());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<BookResponseDTO> listBookById(@PathVariable Integer id){
		return ResponseEntity.status(HttpStatus.SC_OK).body(bookService.listBookById(id));
	}
	
	@PostMapping("/generateBookCopy/{id}")
	public ResponseEntity<ObjectNode> generateBookCopy(@PathVariable Integer id){
		ObjectNode jsonRes=objectMapper.valueToTree(bookService.generateBookCopy(id));
		return ResponseEntity.status(HttpStatus.SC_CREATED).body(jsonRes);
	}

}
