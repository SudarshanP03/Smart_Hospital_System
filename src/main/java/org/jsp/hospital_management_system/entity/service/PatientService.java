package org.jsp.hospital_management_system.entity.service;

import java.util.List;
import java.util.Optional;

import org.jsp.hospital_management_system.entity.Patient;
import org.jsp.hospital_management_system.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PatientService {
	@Autowired
    private PatientRepository repo;

    public Patient savePatient(Patient patient) {
        return repo.save(patient);
    }

    public List<Patient> getAllPatients() {
        return repo.findAll();
    }

    public Optional<Patient> getPatientById(Long id) {
        return repo.findById(id);
    }

    public Patient updatePatient(Long id, Patient patient) {
        return repo.findById(id).map(p -> {
            p.setName(patient.getName());
            p.setEmail(patient.getEmail());
            p.setPhone(patient.getPhone());
            p.setAddress(patient.getAddress());
            return repo.save(p);
        }).orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    public void deletePatient(Long id) {
        repo.deleteById(id);
    }
}
