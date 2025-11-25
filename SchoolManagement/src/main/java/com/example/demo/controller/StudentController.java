package com.example.demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@RestController
public class StudentController {

	@PostMapping("addStudent")
	String addStudent(@RequestBody Student student) {
		StudentService ss = new StudentService();
		return ss.saveStudent(student);

	}
}
