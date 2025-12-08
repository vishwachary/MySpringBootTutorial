package com.mysblearning.mappers;

import com.mysblearning.dto.DepartmentInputDTO;
import com.mysblearning.dto.DepartmentOutputDTO;
import com.mysblearning.entity.Department;
import org.springframework.stereotype.Component;

@Component
public class DepartmentMapper {

    public DepartmentOutputDTO toDepartmentOutputDTO(Department department) {
        DepartmentOutputDTO departmentOutputDTO = new DepartmentOutputDTO();
        departmentOutputDTO.setDepartmentId(department.getDepartmentId());
        departmentOutputDTO.setDepartmentName(department.getDepartmentName());
        departmentOutputDTO.setDepartmentCode(department.getDepartmentCode());
        departmentOutputDTO.setDepartmentAddress(department.getDepartmentAddress());
        return departmentOutputDTO;
    }

    public DepartmentInputDTO toDepartmentInputDTO(Department department) {
         DepartmentInputDTO departmentInputDTO = new DepartmentInputDTO();
         departmentInputDTO.setDepartmentName(department.getDepartmentName());
         departmentInputDTO.setDepartmentCode(department.getDepartmentCode());
         departmentInputDTO.setDepartmentAddress(department.getDepartmentAddress());
         return departmentInputDTO;
    }

    public Department toDepartmentEntity(DepartmentInputDTO input) {
        return Department.builder()
                .departmentName(input.getDepartmentName())
                .departmentAddress(input.getDepartmentAddress())
                .departmentCode(input.getDepartmentCode())
                .build();
    }
}
