package com.mysblearning.service;

import com.mysblearning.dto.DepartmentInputDTO;
import com.mysblearning.dto.DepartmentOutputDTO;

import java.util.List;

public interface DepartmentService {

    public DepartmentOutputDTO addDepartment(DepartmentInputDTO input);
    public List<DepartmentOutputDTO> getAllDepartments();
    public DepartmentOutputDTO getDepartmentById(Long id);
    public void removeDepartmentById(Long id);
    public DepartmentOutputDTO updateDepartment(Long id,DepartmentInputDTO input);
    public DepartmentOutputDTO getDepartmentByName(String name);

}
