package com.eCommerce.adhvini.controller;

import com.eCommerce.adhvini.*;
import com.eCommerce.adhvini.exception.CustomException;
import com.eCommerce.adhvini.repository.ProductRepository;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.util.UriComponents;

@RestController
public class ProductController {
	
	private ProductRepository productRepository;

	
	public ProductController(ProductRepository productRepository) {
		this.productRepository=productRepository;
	}
	
	@GetMapping(path="/products")
	public List<Product> getAllProducts(){
		List<Product> products=productRepository.findAll();
		return products;
	}
	
	@GetMapping(path="/products/{productId}")
	public Optional<Product> getProductById(@PathVariable Integer productId) {
		Optional<Product> product=productRepository.findById(productId);
		
		if(product.isPresent()) {
			throw new CustomException("Product not present");
		}else if(product.get().getQuantity()<1) {
			throw new CustomException("Product out of stock");
		}
		return product;
	}
	
	
	@PostMapping(path="/products/add")
	public ResponseEntity<Product> addProducts(@RequestBody Product product) {
		Product SavedProduct =productRepository.save(product);
		
		URI location=ServletUriComponentsBuilder.fromCurrentRequestUri()
									.path("/{productId}")
									.buildAndExpand(SavedProduct.getProductId()).toUri();
		return ResponseEntity.created(location).build();
	}

}
