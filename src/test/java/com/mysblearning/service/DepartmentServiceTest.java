package com.mysblearning.service;

import com.mysblearning.dto.DepartmentOutputDTO;
import com.mysblearning.entity.Department;
import com.mysblearning.repo.DepartmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringBootTest
class DepartmentServiceTest {

    @Autowired
    private DepartmentService  departmentService;
    DepartmentRepository  departmentRepository = Mockito.mock(DepartmentRepository.class);

   @BeforeEach
   void setUp() {

       MockitoAnnotations.initMocks(this);
       Department returnMockedDepartment = Department.builder()
               .departmentCode("HR01")
               .departmentAddress("1st Floor")
               .departmentName("HR").build();

       when(departmentRepository.findByDepartmentName("HR")).thenReturn(Optional.ofNullable(returnMockedDepartment));

   }


    @Test
    @DisplayName("test service layer by mocking repository and get departmentByName")
    void whenValidInput_thenReturnDepartmentOutputDTO() {
       String departmentName="HR";
        DepartmentOutputDTO outputDTO=
                departmentService.getDepartmentByName(departmentName);
        assertEquals(departmentName,outputDTO.getDepartmentName());
    }
}