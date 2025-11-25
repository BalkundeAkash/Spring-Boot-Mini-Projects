package com.example.demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Staff;
import com.example.demo.service.StaffService;

@RestController
public class StaffController {

	@PostMapping("addStaff")
	String saveSatff(@RequestBody Staff staff)
	{
		StaffService staffService = new StaffService();
		
		String msg = staffService.addStaff(staff);	
		
		return msg;
	}
	
}


