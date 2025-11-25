package com.example.demo.service;

public class PdfServiceImpl  extends DocumentServiceAB{

	@Override
	public void processData() {
		// TODO Auto-generated method stub
		System.out.println("fetching Data from the DB");
	}

	@Override
	public String printData() {
		// TODO Auto-generated method stub
		System.out.println("Printing PDf");
		return "pdf";
	}

}
