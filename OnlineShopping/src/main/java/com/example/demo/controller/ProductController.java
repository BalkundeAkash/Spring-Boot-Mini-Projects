package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Product;
import com.example.demo.service.ProductService;

@RestController
public class ProductController {

	ProductService productService = new ProductService();

	@PostMapping("addProduct")
	String addProduct(@RequestBody Product product) {

		return productService.saveProduct(product);
	}

	@GetMapping("getProduct")
	public Product getProduct() {
		return productService.getProduct();
	}

}
