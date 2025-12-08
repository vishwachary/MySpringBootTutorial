package com.mysblearning.service;

import com.mysblearning.dto.DepartmentInputDTO;
import com.mysblearning.dto.DepartmentOutputDTO;
import com.mysblearning.entity.Department;
import com.mysblearning.exception.DepartmentNotFoundException;
import com.mysblearning.mappers.DepartmentMapper;
import com.mysblearning.repo.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;
    public DepartmentServiceImpl(DepartmentRepository departmentRepository, DepartmentMapper departmentMapper) {
        this.departmentRepository = departmentRepository;
        this.departmentMapper = departmentMapper;
    }
    @Override
    public DepartmentOutputDTO addDepartment(DepartmentInputDTO input) {
        Department departmentEntity = departmentMapper.toDepartmentEntity(input);
        Department departmentSaved = departmentRepository.save(departmentEntity);
        return departmentMapper.toDepartmentOutputDTO(departmentSaved);

    }

    @Override
    public List<DepartmentOutputDTO> getAllDepartments() {
        List<Department> allDepartments = departmentRepository.findAll();
       return allDepartments.stream().map(departmentMapper::toDepartmentOutputDTO).collect(Collectors.toList());
    }

    @Override
    public DepartmentOutputDTO getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .map(departmentMapper::toDepartmentOutputDTO)
                .orElseThrow(() -> new DepartmentNotFoundException("Department not found with id: " + id));
    }

    @Override
    public void removeDepartmentById(Long id) {
        departmentRepository.deleteById(id);
    }

    @Override
    public DepartmentOutputDTO updateDepartment(Long id, DepartmentInputDTO input) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new DepartmentNotFoundException("Department not found with id: " + id));

        department.setDepartmentName(input.getDepartmentName());
        department.setDepartmentAddress(input.getDepartmentAddress());
        department.setDepartmentCode(input.getDepartmentCode());

        Department updated = departmentRepository.save(department);

        return departmentMapper.toDepartmentOutputDTO(updated);
    }

    @Override
    public DepartmentOutputDTO getDepartmentByName(String departmentName) {
        Department department = departmentRepository.findByDepartmentNameIgnoreCase(departmentName)
                .orElseThrow(() -> new DepartmentNotFoundException("Department not found with name : " + departmentName));
      return departmentMapper.toDepartmentOutputDTO(department);

    }
}
