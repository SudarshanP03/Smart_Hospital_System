package org.jsp.hospital_management_system.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Patient {
	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private long id;
	  private String name;
	  private String email;
	  private String phone;
	  private String address;
	  
}
