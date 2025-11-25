package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Doctor;
import com.example.demo.service.DoctorService;

@RestController
public class DoctorController {

	@Autowired
	DoctorService ds;

	@PostMapping("doctor")
	public String addDoctor(@RequestBody Doctor d) {
		ds.saveDoctor(d);
		return "Doctor Added ";
	}

	@GetMapping("doctor/{id}")
	Doctor getDoctor(@PathVariable int id) {
		Doctor d = ds.getDoctor(id);
		return d;
	}

}
