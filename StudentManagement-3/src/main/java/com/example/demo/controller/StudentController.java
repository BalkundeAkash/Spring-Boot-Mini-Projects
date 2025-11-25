package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@RestController
public class StudentController {
	StudentService ss = new StudentService();
	
	
	@PostMapping("student")
	String addStudent(@RequestBody Student s) {
		 ss.saveStudent(s);
		 return "Student is added";
	}
	
	
	@GetMapping("student/{id}")
	Student getStudent(@PathVariable int id)
	{
		ss.getStudentById(id);
		return ss;
	}
	
	
}
