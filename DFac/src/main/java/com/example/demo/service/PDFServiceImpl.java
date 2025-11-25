package com.example.demo.service;



public class PDFServiceImpl implements DocumentService {

	@Override
	public void readData() {
		// TODO Auto-generated method stub
		System.out.println("Reading Data from the PDF");
	}

	@Override
	public void processData() {
		// TODO Auto-generated method stub
		System.out.println("Processing Data for PDF");
	}

	@Override
	public String printInvoice() {
		// TODO Auto-generated method stub
		System.out.println("printing Invoice");
		return "pdf";
	}

}
