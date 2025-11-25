package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.DocumentService;
import com.example.demo.service.ExcelServiceImpl;
import com.example.demo.service.PDFServiceImpl;

@RestController
public class DocuementController {

	@GetMapping("print/{type}")
	public String printInvoice(@PathVariable String type) {

		DocumentService documentService = Factory.createObject(type);
		documentService.readData();
		documentService.processData();
		return documentService.printInvoice();

	}

}

class Factory {
	public static DocumentService createObject(String type) {
		if (type.equals("pdf")) {
			return new PDFServiceImpl();
		}

		if (type.equals("excel")) {
			return new ExcelServiceImpl();

		}
		return null;
	}
}
