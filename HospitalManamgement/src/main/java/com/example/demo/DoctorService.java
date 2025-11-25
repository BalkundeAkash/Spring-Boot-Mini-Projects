package com.example.demo;

public class DoctorService {

	String addDoctor(Doctor doctor) {

		if (doctor.getAge() < 18 && doctor.getAddress().equals("pune")) {
			System.out.println("Not Eligible");
			return doctor.getName() + "Your Not Added in DB" + "City:" + doctor.getAddress();
		}
		{
			System.out.println("Added in DB");
			return doctor.getName() + "Your added in DB" + "City:" + doctor.getAddress();
		}

	}

}
