package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.DocumentService;
import com.example.demo.service.ExcelServiceImpl;

@RestController
public class DocumentController {

	@GetMapping("print/{type}")
	public String printInvoice(@PathVariable String type) {

		DocumentService documentService = com.example.demo.factroy.Factory.createObject(type);

		
		documentService.readData();
		documentService.processData();
		return documentService.printData();

	}
}
