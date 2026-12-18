package com.gabrieldev.ms.products.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gabrieldev.ms.products.entities.Product;
import com.gabrieldev.ms.products.services.IProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	
	final private IProductService service;
	
	public ProductController(IProductService service) {
		this.service=service;
	}
	
	@GetMapping
	public ResponseEntity<List<Product>> list(){
		//es lo mismo que hacer el ResponseEntity.ok(), solo que lo escribi para ver otra forma de formar 
		//la respuesta.
		return ResponseEntity.status(200).body(this.service.findAll());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Product> details(@PathVariable Long id) {
		Optional<Product> optProduct=service.findById(id);
		if(optProduct.isPresent()) {
			return ResponseEntity.ok(optProduct.orElseThrow());
		}
		return ResponseEntity.notFound().build();
	}

}
