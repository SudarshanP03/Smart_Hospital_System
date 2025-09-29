package org.jsp.hospital_management_system.entity.service;

import org.jsp.hospital_management_system.entity.Appointment;
import org.jsp.hospital_management_system.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class AppointmentService {
	@Autowired
    private AppointmentRepository repo;

    public Appointment saveAppointment(Appointment appointment) {
        return repo.save(appointment);
    }

    public List<Appointment> getAllAppointments() {
        return repo.findAll();
    }

    public Optional<Appointment> getAppointmentById(Long id) {
        return repo.findById(id);
    }

    public Appointment updateAppointment(Long id, Appointment appointment) {
        return repo.findById(id).map(a -> {
            a.setPatient(appointment.getPatient());
            a.setDoctor(appointment.getDoctor());
            a.setAppointmentDateTime(appointment.getAppointmentDateTime());
            a.setStatus(appointment.getStatus());
            a.setNotes(appointment.getNotes());
            return repo.save(a);
        }).orElseThrow(() -> new RuntimeException("Appointment not found"));
    }

    public void deleteAppointment(Long id) {
        repo.deleteById(id);
    }
}
