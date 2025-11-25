package com.example.demo.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service(value = "abc")
@Primary
public class CollegeStudentServiceImpl  implements StudentService{

	@Override
	public String getFees() {
		// TODO Auto-generated method stub
		return "fees is 250k";
	}

}
