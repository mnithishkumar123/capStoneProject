package com.comcubs.capStoneProject.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeRequest {
    @NotBlank(message = "Employee ID cannot be blank")
    private String employeeId;

    @NotBlank(message = "First name cannot be blank")
    private String firstName;

    @NotBlank(message = "Last name cannot be blank")
    private String lastName;

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Email must be in valid format")
    private String email;

    @NotBlank(message = "Phone cannot be blank")
    @Pattern(regexp = "^\\d{10}$", message = "Phone must be exactly 10 digits")
    private String phone;

    private String designation;

    @NotBlank(message = "Department cannot be blank")
    @Pattern(regexp = "IT|HR|Finance|Admin", message = "Department must be IT, HR, Finance, or Admin")
    private String department;

    @NotBlank(message = "Status cannot be blank")
    @Pattern(regexp = "Active|Inactive|Resigned", message = "Status must be Active, Inactive, or Resigned")
    private String status;

    @Valid
    private List<SkillDto> skills;
}
