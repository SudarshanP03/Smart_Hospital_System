package org.jsp.hospital_management_system.entity.service;

import org.jsp.hospital_management_system.entity.Doctor;
import org.jsp.hospital_management_system.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DoctorService {
	@Autowired
    private DoctorRepository repo;

    public Doctor saveDoctor(Doctor doctor) {
        return repo.save(doctor);
    }

    public List<Doctor> getAllDoctors() {
        return repo.findAll();
    }

    public Optional<Doctor> getDoctorById(Long id) {
        return repo.findById(id);
    }

    public Doctor updateDoctor(Long id, Doctor doctor) {
        return repo.findById(id).map(d -> {
            d.setName(doctor.getName());
            d.setSpecialization(doctor.getSpecialization());
            d.setDepartment(doctor.getDepartment());
            return repo.save(d);
        }).orElseThrow(() -> new RuntimeException("Doctor not found"));
    }

    public void deleteDoctor(Long id) {
        repo.deleteById(id);
    }
}
