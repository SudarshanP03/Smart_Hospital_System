package org.jsp.hospital_management_system.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Doctor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String specialization;
	@ManyToOne
	@JoinColumn(name = "department_id")
	private Department department;
}
