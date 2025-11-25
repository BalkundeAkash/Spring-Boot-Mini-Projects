package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.CollegeStudentServiceImpl;
import com.example.demo.service.SchoolStudentServiceImpl;
import com.example.demo.service.StudentService;

@RestController
public class StudentController {

	// java reflection
	private StudentService studentService;

	// Setter method
//	public void setStudentService(@Qualifier("schoolStudentServiceImpl") CollegeStudentServiceImpl studentService) {
//		System.out.println("+++++");
//		this.studentService = studentService;
//	}
//

	// constructor inj
	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}

	@GetMapping("fees")
	public String getFees() {
		return studentService.getFees();
	}
}
