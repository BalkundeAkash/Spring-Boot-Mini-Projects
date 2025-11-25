package com.example.demo.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.factory.Factory;
import com.example.demo.service.DocumentService;

@RestController
public class DocuementController {

	@GetMapping("print/{type}")
	public String printInvoice(@PathVariable String type) {
		DocumentService documentService = Factory.createObject(type);
		return documentService.printInvoice();
	}
}
