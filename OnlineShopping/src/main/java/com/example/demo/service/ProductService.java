package com.example.demo.service;

import com.example.demo.entity.Product;

public class ProductService {

	public String saveProduct(Product product) {
		return "Product is saved in database";
	}

	public Product getProduct() {
		Product p = new Product();
		p.setName("HeadSet");
		p.setLabel("This box contains the Headset");
		p.setId("326637");

		return p;
	}

}
