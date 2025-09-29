package org.jsp.hospital_management_system.entity.controller;

import java.util.List;

import org.jsp.hospital_management_system.entity.Department;
import org.jsp.hospital_management_system.entity.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/departments")
@CrossOrigin(origins = "*")
public class DepartmentController {
	@Autowired
	private DepartmentService departmentservice;
	
	@PostMapping
	public ResponseEntity<Department> createDepartment(@RequestBody Department department){
		return ResponseEntity.ok(departmentservice.saveDepartment(department));
	}
	
	@GetMapping
	public ResponseEntity<List<Department>> getAllDepartment(){
		return ResponseEntity.ok(departmentservice.getAllDepartments());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Department> getDepartmentById(@PathVariable Long id){
		return ResponseEntity.of(departmentservice.getDepartmentById(id));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Department> updateDepartment(@PathVariable Long id,@RequestBody Department department){
		return ResponseEntity.ok(departmentservice.updateDepartment(id,department));
	}
	
	@DeleteMapping("/{id}")
	public String deleteDepartment(@PathVariable Long id) {
		departmentservice.deleteDepartment(id);
		return "Department Deleted Successfully";
	}
}
