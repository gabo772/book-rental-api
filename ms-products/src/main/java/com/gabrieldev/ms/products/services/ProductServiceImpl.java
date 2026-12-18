package com.gabrieldev.ms.products.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gabrieldev.ms.products.entities.Product;
import com.gabrieldev.ms.products.repositories.ProductRepository;


@Service
public class ProductServiceImpl implements IProductService {

	final private ProductRepository productRepository;
	
	public ProductServiceImpl(ProductRepository productRepository){
		this.productRepository=productRepository;
		
	}
	
	
	@Override
	@Transactional(readOnly = true)
	public List<Product> findAll() {
		// TODO Auto-generated method stub
		return (List<Product>) productRepository.findAll();
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Product> findById(Long id) {
		// TODO Auto-generated method stub
		return productRepository.findById(id);
	}
	
	

}
