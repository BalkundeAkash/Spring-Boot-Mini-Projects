package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.DocuementService;
import com.example.demo.service.ExcelDocuementService;
import com.example.demo.service.PDFDocumentService;

@RestController
public class DocumentController {

	@GetMapping("print/{type}")
	public String printInvoice(@PathVariable String type) {

		DocuementService ds = null;

		if (type.equals("pdf")) {
			ds = new PDFDocumentService();
		}

		if (type.equals("excel")) {
			ds = new ExcelDocuementService();
		}

		ds.readData();
		ds.processData();
		return ds.printData();

	}

}
