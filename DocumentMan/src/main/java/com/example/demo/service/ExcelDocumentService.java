package com.example.demo.service;

public class ExcelDocumentService extends DocuementServiceA {

	@Override
	public void processData() {
		// TODO Auto-generated method stub
		System.out.println("Processing Data for the Excel");
	}

	@Override
	public String printInvoice() {
		// TODO Auto-generated method stub
		return "excel";
	}

}
