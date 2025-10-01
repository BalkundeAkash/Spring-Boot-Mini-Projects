package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

	@Autowired
	StudentService studentService;

	@PostMapping("/add")
	public String addStudent(@RequestBody Student student) {

		return studentService.addStudent(student);

	}

	@GetMapping("/all")
	public List<Student> getAllStudents() {

		return studentService.getAllStuent();

	}

	@GetMapping("/{id}")
	public Student getStudentsById(@PathVariable int id) {
		return studentService.getStudentById(id);
	}

	@PutMapping("/update/{id}")
	public String updateStudent(@PathVariable int id, @RequestBody Student updatedStudent) {

		return studentService.udateStudent(id, updatedStudent);
	}

	@DeleteMapping("/delete/{id}")
	public String deleteStudent(@PathVariable int id) {
		return studentService.deleteStudent(id);
	}
}
