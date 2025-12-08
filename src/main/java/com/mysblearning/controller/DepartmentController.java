package com.mysblearning.controller;


import com.mysblearning.dto.DepartmentInputDTO;
import com.mysblearning.dto.DepartmentOutputDTO;
import com.mysblearning.service.DepartmentService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1")
public class DepartmentController {

    private final Logger log = LoggerFactory.getLogger(DepartmentController.class);

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping("/departments")
    public ResponseEntity<DepartmentOutputDTO> addDepartment(@Valid @RequestBody DepartmentInputDTO departmentInputDTO) {
        log.info("REST request to save Department : {}", departmentInputDTO);
        DepartmentOutputDTO departmentOutputDTO = departmentService.addDepartment(departmentInputDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(departmentOutputDTO);

    }

    @GetMapping("/departments")
    public ResponseEntity<List<DepartmentOutputDTO>> getDepartment() {
        return ResponseEntity.ok().body(departmentService.getAllDepartments());
    }


    @GetMapping("/departments/{id}")
    public ResponseEntity<DepartmentOutputDTO> getDepartmentById(@PathVariable Long id) {
        log.info("REST request to get Department : {}", id);
        return ResponseEntity.ok().body(departmentService.getDepartmentById(id));
    }

    @DeleteMapping("/departments/{id}")
    public ResponseEntity<String> removeDepartmentById(@PathVariable Long id) {
        departmentService.removeDepartmentById(id);
        return ResponseEntity.ok("Department with id " + id  +"deleted successfully");
    }

    @PutMapping("/departments/{id}")
    public ResponseEntity<DepartmentOutputDTO> updateDepartment(@PathVariable Long id ,
                                                   @Valid @RequestBody DepartmentInputDTO departmentInputDTO) {
        log.info("REST request to update Department With id and dto : {}", id ,departmentInputDTO);

        DepartmentOutputDTO  departmentOutputDTO = departmentService.updateDepartment(id ,departmentInputDTO);
       // return ResponseEntity.ok("Department with id " + id  +"updated successfully");
        return ResponseEntity.status(HttpStatus.OK).body(departmentOutputDTO);

    }

    @GetMapping("/departments/name/{name}")
    public ResponseEntity<DepartmentOutputDTO> getDepartmentByName(@PathVariable String  name) {
        return ResponseEntity.ok().body(departmentService.getDepartmentByName(name));
    }

    @GetMapping("/departments/name")
    public ResponseEntity<DepartmentOutputDTO> getDepartmentByNameWithRequestParams(@RequestParam String  name) {
        return ResponseEntity.ok().body(departmentService.getDepartmentByName(name));
    }

}
