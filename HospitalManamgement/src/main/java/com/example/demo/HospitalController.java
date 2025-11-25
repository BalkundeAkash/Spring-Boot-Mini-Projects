package com.example.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HospitalController {

	@PostMapping("openAccount")
	public String openAccount(@RequestBody Doctor doctor) {
		DoctorService ds = new DoctorService();
		String msg = ds.addDoctor(doctor);
		return msg;
	}
}
