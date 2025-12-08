package com.mysblearning.repo;

import com.mysblearning.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department, Long> {


    public Optional<Department> findByDepartmentName(String  departmentName);
    public Optional<Department> findByDepartmentNameIgnoreCase(String  departmentName);
}
