package com.comcubs.capStoneProject.controller;

import com.comcubs.capStoneProject.dto.EmployeeRequest;
import com.comcubs.capStoneProject.dto.EmployeeResponse;
import com.comcubs.capStoneProject.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
@Tag(name = "Employee Management", description = "APIs for managing employee profiles and skills")
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    @Operation(summary = "Create a new employee", description = "Creates a new employee with the provided details")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Employee created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    public ResponseEntity<EmployeeResponse> createEmployee(@Valid @RequestBody EmployeeRequest request) {
        EmployeeResponse response = employeeService.createEmployee(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping
    @Operation(summary = "Update an existing employee", description = "Updates an existing employee with the provided details")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Employee updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "404", description = "Employee not found")
    })
    public ResponseEntity<EmployeeResponse> updateEmployee(@Valid @RequestBody EmployeeRequest request) {
        EmployeeResponse response = employeeService.updateEmployee(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{employeeId}")
    @Operation(summary = "Get employee by ID", description = "Retrieves an employee by their employee ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Employee found"),
            @ApiResponse(responseCode = "404", description = "Employee not found")
    })
    public ResponseEntity<EmployeeResponse> getEmployeeById(
            @Parameter(description = "Employee ID", required = true) @PathVariable String employeeId) {
        EmployeeResponse response = employeeService.getEmployeeById(employeeId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{employeeId}")
    @Operation(summary = "Delete an employee", description = "Deletes an employee by their employee ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Employee deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Employee not found")
    })
    public ResponseEntity<Void> deleteEmployee(
            @Parameter(description = "Employee ID", required = true) @PathVariable String employeeId) {
        employeeService.deleteEmployee(employeeId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    @Operation(summary = "Advanced search for employees", description = "Search employees with dynamic filters, regex patterns, sorting, and pagination")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Search completed successfully")
    })
    public ResponseEntity<Page<EmployeeResponse>> searchEmployees(
            @Parameter(description = "Department filter (supports comma-separated values)") @RequestParam(required = false) String department,

            @Parameter(description = "Status filter (supports comma-separated values)") @RequestParam(required = false) String status,

            @Parameter(description = "Designation filter (supports comma-separated values)") @RequestParam(required = false) String designation,

            @Parameter(description = "First name filter (supports regex patterns like ^Ra, .*test.*)") @RequestParam(required = false) String firstName,

            @Parameter(description = "Last name filter (supports regex patterns like Sharma$)") @RequestParam(required = false) String lastName,

            @Parameter(description = "Email filter (supports regex patterns)") @RequestParam(required = false) String email,

            @Parameter(description = "Sort criteria (format: fieldName,direction e.g., firstName,asc)") @RequestParam(required = false) String sort,

            @Parameter(description = "Offset for pagination (default: 0)") @RequestParam(required = false) Integer offset,

            @Parameter(description = "Limit for pagination (default: 20)") @RequestParam(required = false) Integer limit) {

        Page<EmployeeResponse> response = employeeService.searchEmployees(
                department, status, designation, firstName, lastName, email, sort, offset, limit);
        return ResponseEntity.ok(response);
    }
}
