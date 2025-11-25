package com.example.demo.service;

import java.util.Optional;

import com.example.demo.entity.Doctor;

public interface DoctorService {

	void deleteDoctor(Doctor d);

	void saveDoctor(Doctor d);

	Doctor getDoctor(int id);

}
