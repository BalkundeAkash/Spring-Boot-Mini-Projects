package com.example.demo.factory;

import com.example.demo.service.DocumentService;
import com.example.demo.service.ExcelServiceImpl;
import com.example.demo.service.PdfServiceImpl;
import com.example.demo.service.WordServiceImpl;

public class Factory {

	public static DocumentService createObject(String type) {
		if (type.equals("pdf"))
			return new PdfServiceImpl();

		if (type.equals("word"))
			return new WordServiceImpl();

		if (type.equals("excel"))
			return new ExcelServiceImpl();

		return null;
	
	}
}
