package com.example.demo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Doctor;
import com.example.demo.repository.DoctorRepository;

@Service
public class DoctorServiceImpl implements DoctorService {

	@Autowired
	DoctorRepository dr;

	@Override
	public void deleteDoctor(Doctor d) {
		// TODO Auto-generated method stub
		dr.delete(d);
	}

	@Override
	public void saveDoctor(Doctor d) {
		// TODO Auto-generated method stub
		dr.save(d);
	}

	@Override
	public Doctor getDoctor(int id) {
		// TODO Auto-generated method stub

		Optional<Doctor> o = dr.findById(id);
		Doctor d = o.get();
		return d;

	}

}
