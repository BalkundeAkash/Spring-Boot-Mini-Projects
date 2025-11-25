package com.example.demo.service;

public class ExcelServiceImpl  implements DocumentService {

	@Override
	public void readData() {
		// TODO Auto-generated method stub
		System.out.println("Reading Data from DB");
	}

	@Override
	public void processData() {
		// TODO Auto-generated method stub
		System.out.println("Fetching Data From Db");
	}

	@Override
	public String printData() {
		// TODO Auto-generated method stub
		System.out.println("Printing Excel");
		return "excel";
	}

}
