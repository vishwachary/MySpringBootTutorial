package com.mysblearning.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mysblearning.dto.DepartmentInputDTO;
import com.mysblearning.dto.DepartmentOutputDTO;
import com.mysblearning.service.DepartmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@WebMvcTest(DepartmentController.class)
class DepartmentControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    DepartmentService departmentService = Mockito.mock(DepartmentService.class);
    private DepartmentOutputDTO departmentoutputDTO;
    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {

        departmentoutputDTO=  departmentoutputDTO.builder()
                .departmentId(7L)
                .departmentCode("IT-06")
                .departmentAddress("Bengaluru")
                .departmentName("IT").build();

    }

    @Test
    void addDepartment() throws Exception {
       DepartmentInputDTO inputDepartment=  DepartmentInputDTO.builder()
                .departmentCode("IT-06")
                .departmentAddress("Bengaluru")
                .departmentName("IT").build();

        String inputJson = objectMapper.writeValueAsString(inputDepartment);

       Mockito.when(departmentService.addDepartment(inputDepartment))
               .thenReturn(departmentoutputDTO);

        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/departments")
                .contentType(MediaType.APPLICATION_JSON).content(inputJson)).andExpect(MockMvcResultMatchers.status().isCreated());


    }

    @Test
    void getDepartmentById() {
    }
}