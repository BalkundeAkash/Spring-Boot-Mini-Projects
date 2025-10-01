package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Student;

public interface StudentService {

	public String addStudent(Student student);

	List<Student> getAllStuent();

	Student getStudentById(int id);

	String udateStudent(int id, Student updatedStudent);

	String deleteStudent(int id);

}
