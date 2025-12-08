package com.mysblearning.repo;

import com.mysblearning.entity.Department;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class DepartmentRepositoryTest {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    TestEntityManager  testEntityManager;

    @BeforeEach
    void setUp() {
        Department returnMockedDepartment = Department.builder()
                .departmentCode("MECH-011")
                .departmentAddress("Bengaluru")
                .departmentName("MECHANICAL").build();
        testEntityManager.persist(returnMockedDepartment);

    }

    @Test
    public void whenfindById_thenReturnMockedDepartment() {

        Department mocksaved=departmentRepository.findById(1L).get();
        assertNotNull(departmentRepository.findById(1L).get());
        assertEquals(mocksaved.getDepartmentCode(), "MECH-011");
    }
}