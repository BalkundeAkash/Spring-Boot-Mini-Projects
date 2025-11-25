package com.example.demo.service;

import javax.print.Doc;

public class ExcelDocumentService implements DocuementService {

	@Override
	public void readData() {
		// TODO Auto-generated method stub
		System.out.println("Read data from DB");
	}

	@Override
	public void processData() {
		// TODO Auto-generated method stub
		System.out.println("Process Data for the Excel");

	}

	@Override
	public String printData() {
		// TODO Auto-generated method stub

		return "excel";
	}

}
