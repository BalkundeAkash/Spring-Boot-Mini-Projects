package com.example.demo.service;

public class WordServiceImpl extends DocumentServiceAB {

	@Override
	public void processData() {
		// TODO Auto-generated method stub
		System.out.println("Fetching Data from DB");
	}

	@Override
	public String printData() {
		// TODO Auto-generated method stub
		System.out.println("Printing Word Data");
		return "word";
	}

}
