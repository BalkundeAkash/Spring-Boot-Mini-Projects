package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.serivce.ExcelDocuementService;

@RestController
public class DocuementController {

	@GetMapping("print")
	public String printInvoice() {
		ExcelDocuementService eds = new ExcelDocuementService();

		eds.getDataFromExcel();
		eds.processDataForExcel();
		return eds.printData();
	}
}
