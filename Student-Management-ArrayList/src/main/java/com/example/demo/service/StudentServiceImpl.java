package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;

@Service
public class StudentServiceImpl implements StudentService {

	private List<Student> students = new ArrayList<>();

	@Override
	public String addStudent(Student student) {

		students.add(student);

		return "Student added Successfully";
	}

	@Override
	public List<Student> getAllStuent() {

		return students;
	}

	@Override
	public Student getStudentById(int id) {
		
		
		return students.stream()
				.filter(student -> student.getId()== id)
				.findFirst()
				.orElse(null);
	}

	@Override
	public String udateStudent(int id, Student updatedStudent) {
		for(Student student : students)
		{
			if(student.getId()==id )
			{
				student.setName(updatedStudent.getName());
				student.setEmail(updatedStudent.getEmail());
				student.setCourse(updatedStudent.getCourse());
				return "Student Updated Successfully";
			}
		}
		return "Student Not Found";
		
		
	}

	@Override
	public String deleteStudent(int id) {
		boolean removed = students.removeIf(student -> student.getId() ==id);
		return removed ? "Student Deleted  Successfully " :"Student not found";
						
		
	}

}
