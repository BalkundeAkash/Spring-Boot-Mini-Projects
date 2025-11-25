package com.example.demo.factory;

import com.example.demo.service.ExcelDocumentService;
import com.example.demo.service.PDFDocumentService;

public class Factory {

	public static Object createObject(String type) {
		if (type.equals("pdf")) {
			Object o = new PDFDocumentService();
			return o;
		}

		if (type.equals("excel")) {
			Object o = new ExcelDocumentService();
			return o;
		}
		
		return null;
	}

}
