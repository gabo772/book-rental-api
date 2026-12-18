package com.gabrieldev.ms.products.services;

import java.util.List;
import java.util.Optional;

import com.gabrieldev.ms.products.entities.Product;

public interface IProductService {
	
	List<Product> findAll();
	Optional<Product> findById(Long id);

}
