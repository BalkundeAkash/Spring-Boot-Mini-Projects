package com.example.demo.service;

public class PDFDocumetService  implements DocuementService{

	@Override
	public void readData() {
		// TODO Auto-generated method stub
		System.out.println("Read Data from DB");
	}

	@Override
	public void processData() {
		// TODO Auto-generated method stub
		System.out.println("Process Data for PDF");
	}

	@Override
	public String printData() {
		// TODO Auto-generated method stub
		return "pdf";
	}

}
