package com.example.demo.service;

public class ExcelDocuementService  implements DocuementService{

	@Override
	public void readData() {
		// TODO Auto-generated method stub
		System.out.println("reading Data from DB");
	}

	@Override
	public void processData() {
		// TODO Auto-generated method stub
		System.out.println("Processing Data for Excel");
	}

	@Override
	public String printData() {
		// TODO Auto-generated method stub
		return "excel";
	}

	
}
