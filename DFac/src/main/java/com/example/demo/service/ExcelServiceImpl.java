package com.example.demo.service;



public class ExcelServiceImpl implements DocumentService {

	@Override
	public void readData() {
		// TODO Auto-generated method stub
		System.out.println("Reading From the Data from the Excel");
	}

	@Override
	public void processData() {
		// TODO Auto-generated method stub
		System.out.println("Fetching Data from DB");
	}

	@Override
	public String printInvoice() {
		// TODO Auto-generated method stub
		System.out.println("printing Excel");
		return "excel";
	}

}
