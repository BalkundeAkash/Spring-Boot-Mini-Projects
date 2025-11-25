package com.example.demo.serivce;

public class PDFDocumentService {

	public void getDataFromPDF() {
		System.out.println("Read Data");
	}

	public void processDataForPDF() {
		System.out.println("Processing Data");
	}

	public String printData() {
		System.out.println("Printing Data");
		return "excel";
	}
}
