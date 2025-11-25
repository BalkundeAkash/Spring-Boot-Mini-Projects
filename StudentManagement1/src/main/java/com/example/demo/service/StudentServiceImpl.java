package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	StudentRepository sr;

	@Override
	public void saveStudent(Student s) {
		// TODO Auto-generated method stub

		sr.save(s);
	}

	@Override
	public void deleteStudent(int id) {
		// TODO Auto-generated method stub

		sr.deleteById(id);
	}

}
