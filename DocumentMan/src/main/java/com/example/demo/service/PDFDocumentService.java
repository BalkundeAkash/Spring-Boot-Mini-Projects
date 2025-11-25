package com.example.demo.service;

public class PDFDocumentService extends DocuementServiceA {

	@Override
	public void processData() {
		// TODO Auto-generated method stub
		System.out.println("processing Data for PDF");
	}

	@Override
	public String printInvoice() {
		// TODO Auto-generated method stub
		System.out.println("print pdf");
		return "pdf";
	}

}
