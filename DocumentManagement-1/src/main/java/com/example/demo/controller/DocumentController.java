package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.DocumentService;
import com.example.demo.service.ExcelServisceImpl;
import com.example.demo.service.PDFServiceImpl;

@RestController
public class DocumentController {

	@GetMapping("print/{type}")
	public String printInvoice(@PathVariable String type) {
		DocumentService ds = null;

		if (type.equals("pdf")) {
			ds = new PDFServiceImpl();
		}

		if (type.equals("excel")) {
			ds = new ExcelServisceImpl();
		}

		ds.readData();
		ds.processData();
		return ds.printData();
	}

}
