package org.jsp.hospital_management_system.entity.controller;

import java.util.List;

import org.jsp.hospital_management_system.entity.Patient;
import org.jsp.hospital_management_system.entity.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "*")
public class PatientController {

	@Autowired
	private PatientService patientservice;

	@PostMapping
	public ResponseEntity<Patient> createPatient(@RequestBody Patient patient){
		return ResponseEntity.ok(patientservice.savePatient(patient));
	}
	
	@GetMapping
	public ResponseEntity<List<Patient>> getAllPatients(){
		return ResponseEntity.ok(patientservice.getAllPatients());
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Patient> updatePatient(@PathVariable Long id ,@RequestBody Patient patient) {
		return ResponseEntity.ok(patientservice.updatePatient(id,patient));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Patient> getPatientById(@PathVariable Long id){
		return ResponseEntity.of(patientservice.getPatientById(id));
	}
	
	@DeleteMapping("/{id}")
	public String deletePatient(@PathVariable Long id){
		patientservice.deletePatient(id);
		return "Patient Details Deleted Successfully";
	}
}
