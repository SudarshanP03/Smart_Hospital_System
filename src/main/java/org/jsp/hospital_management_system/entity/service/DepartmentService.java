package org.jsp.hospital_management_system.entity.service;

import org.jsp.hospital_management_system.entity.Department;
import org.jsp.hospital_management_system.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository repo;

    public Department saveDepartment(Department dept) {
        return repo.save(dept);
    }

    public List<Department> getAllDepartments() {
        return repo.findAll();
    }

    public Optional<Department> getDepartmentById(Long id) {
        return repo.findById(id);
    }

    public Department updateDepartment(Long id, Department dept) {
        return repo.findById(id).map(d -> {
            d.setName(dept.getName());
            return repo.save(d);
        }).orElseThrow(() -> new RuntimeException("Department not found"));
    }

    public void deleteDepartment(Long id) {
        repo.deleteById(id);
    }
}
