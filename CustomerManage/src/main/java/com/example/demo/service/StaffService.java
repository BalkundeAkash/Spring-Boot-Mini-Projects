package com.example.demo.service;

import com.example.demo.entity.Staff;

public class StaffService {
	
	public String addStaff(Staff staff)
	{
		System.out.println("Saving in Database");
	
		return staff.getName() +   "Saved in DB";
	}

}
