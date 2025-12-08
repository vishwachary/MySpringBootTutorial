package com.mysblearning.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DepartmentInputDTO {
    @NotBlank(message = "Department name is required")
    private String departmentName;
    //@Email
    private String departmentAddress;

    @Size(max = 10, message = "Code must be less than 10 characters")
    private String departmentCode;
}

