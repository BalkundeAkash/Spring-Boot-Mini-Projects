package com.example.demo.service;

public class PdfServiceImpl implements DocumentService {

	@Override
	public void readData() {
		// TODO Auto-generated method stub
		System.out.println("Reading Data From DB");
	}

	@Override
	public void processData() {
		// TODO Auto-generated method stub
		
		System.out.println("Fetching Data from Db");
	}

	@Override
	public String printData() {
		// TODO Auto-generated method stub
		System.out.println("Printing PDF");
		return "pdf";
	}

}
