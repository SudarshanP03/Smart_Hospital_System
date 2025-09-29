package org.jsp.hospital_management_system.entity.controller;

import java.util.List;

import org.jsp.hospital_management_system.entity.Appointment;
import org.jsp.hospital_management_system.entity.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {
	    @Autowired
	    private AppointmentService service;

	    @PostMapping
	    public ResponseEntity<Appointment> createAppointment(@RequestBody Appointment appointment) {
	        return ResponseEntity.ok(service.saveAppointment(appointment));
	    }

	    @GetMapping
	    public ResponseEntity<List<Appointment>> getAllAppointments() {
	        return ResponseEntity.ok(service.getAllAppointments());
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Appointment> getAppointmentById(@PathVariable Long id) {
	        return ResponseEntity.of(service.getAppointmentById(id));
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<Appointment> updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment) {
	        return ResponseEntity.ok(service.updateAppointment(id, appointment));
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id) {
	        service.deleteAppointment(id);
	        return ResponseEntity.noContent().build();
	    }
}
