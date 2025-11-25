package com.example.demo.service;

public class PdfServiceImpl extends DocumentServiceAB{

	@Override
	public void processData() {
		// TODO Auto-generated method stub
		System.out.println("Fetching Data From DB");
	}

	@Override
	public String printData() {
		// TODO Auto-generated method stub
		System.out.println("Printing PDF");
		return "pdf";
	}

}
