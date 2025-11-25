package com.example.demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Teacher;
import com.example.demo.service.TeacherService;

@RestController
public class TeacherController {

	@PostMapping("addTeacher")
	String addTeacher(@RequestBody Teacher teacher) {
		TeacherService ts = new TeacherService();
		return ts.saveTeacher(teacher);

	}

}
