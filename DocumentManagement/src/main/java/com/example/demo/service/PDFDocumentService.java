package com.example.demo.service;

public class PDFDocumentService  implements DocuementService{

	@Override
	public void readData() {
		// TODO Auto-generated method stub
		System.out.println("Reading Data from DB");
	}

	@Override
	public void processData() {
		// TODO Auto-generated method stub
		System.out.println("Processing Data for PDF");
	}

	@Override
	public String printData() {
		// TODO Auto-generated method stub
		return "pdf";
	}

	

}
