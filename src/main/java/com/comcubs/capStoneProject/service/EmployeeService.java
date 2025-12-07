package com.comcubs.capStoneProject.service;

import com.comcubs.capStoneProject.dto.EmployeeRequest;
import com.comcubs.capStoneProject.dto.EmployeeResponse;
import com.comcubs.capStoneProject.dto.SkillDto;
import com.comcubs.capStoneProject.entity.Employee;
import com.comcubs.capStoneProject.entity.Skill;
import com.comcubs.capStoneProject.exception.DepartmentValidationException;
import com.comcubs.capStoneProject.exception.EmployeeNotFoundException;
import com.comcubs.capStoneProject.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final MongoTemplate mongoTemplate;

    private static final List<String> VALID_DEPARTMENTS = Arrays.asList("IT", "HR", "Finance", "Admin");
    private static final List<String> VALID_STATUSES = Arrays.asList("Active", "Inactive", "Resigned");
    private static final List<String> VALID_PROFICIENCIES = Arrays.asList("Beginner", "Intermediate", "Expert");

    public EmployeeResponse createEmployee(EmployeeRequest request) {
        validateDepartment(request.getDepartment());
        validateStatus(request.getStatus());
        if (request.getSkills() != null) {
            validateSkills(request.getSkills());
        }

        Employee employee = convertToEntity(request);
        Employee savedEmployee = employeeRepository.save(employee);
        return convertToResponse(savedEmployee);
    }

    public EmployeeResponse updateEmployee(EmployeeRequest request) {
        Employee existingEmployee = employeeRepository.findByEmployeeId(request.getEmployeeId())
                .orElseThrow(() -> new EmployeeNotFoundException(
                        "Employee with ID '" + request.getEmployeeId() + "' not found"));

        validateDepartment(request.getDepartment());
        validateStatus(request.getStatus());
        if (request.getSkills() != null) {
            validateSkills(request.getSkills());
        }

        Employee employee = convertToEntity(request);
        Employee updatedEmployee = employeeRepository.save(employee);
        return convertToResponse(updatedEmployee);
    }

    public EmployeeResponse getEmployeeById(String employeeId) {
        Employee employee = employeeRepository.findByEmployeeId(employeeId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee with ID '" + employeeId + "' not found"));
        return convertToResponse(employee);
    }

    public void deleteEmployee(String employeeId) {
        Employee employee = employeeRepository.findByEmployeeId(employeeId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee with ID '" + employeeId + "' not found"));
        employeeRepository.deleteByEmployeeId(employeeId);
    }

    public Page<EmployeeResponse> searchEmployees(
            String department, String status, String designation, String firstName,
            String lastName, String email, String sort, Integer offset, Integer limit) {

        Query query = new Query();
        Criteria criteria = new Criteria();

        // Handle multi-value filters
        if (StringUtils.hasText(department)) {
            List<String> departments = Arrays.asList(department.split(","));
            criteria.and("department").in(departments);
        }

        if (StringUtils.hasText(status)) {
            List<String> statuses = Arrays.asList(status.split(","));
            criteria.and("status").in(statuses);
        }

        if (StringUtils.hasText(designation)) {
            List<String> designations = Arrays.asList(designation.split(","));
            criteria.and("designation").in(designations);
        }

        // Handle regex patterns
        if (StringUtils.hasText(firstName)) {
            Pattern pattern = Pattern.compile(firstName, Pattern.CASE_INSENSITIVE);
            criteria.and("firstName").regex(pattern);
        }

        if (StringUtils.hasText(lastName)) {
            Pattern pattern = Pattern.compile(lastName, Pattern.CASE_INSENSITIVE);
            criteria.and("lastName").regex(pattern);
        }

        if (StringUtils.hasText(email)) {
            Pattern pattern = Pattern.compile(email, Pattern.CASE_INSENSITIVE);
            criteria.and("email").regex(pattern);
        }

        query.addCriteria(criteria);

        // Handle sorting
        if (StringUtils.hasText(sort)) {
            String[] sortParams = sort.split(",");
            if (sortParams.length == 2) {
                String field = sortParams[0].trim();
                String direction = sortParams[1].trim();
                Sort.Direction sortDirection = "desc".equalsIgnoreCase(direction)
                        ? Sort.Direction.DESC
                        : Sort.Direction.ASC;
                query.with(Sort.by(sortDirection, field));
            }
        }

        // Handle pagination
        int pageOffset = (offset != null && offset >= 0) ? offset : 0;
        int pageLimit = (limit != null && limit > 0) ? limit : 20;
        int pageNumber = pageOffset / pageLimit;
        Pageable pageable = PageRequest.of(pageNumber, pageLimit);
        query.with(pageable);

        List<Employee> employees = mongoTemplate.find(query, Employee.class);
        long total = mongoTemplate.count(query, Employee.class);

        List<EmployeeResponse> employeeResponses = employees.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return new org.springframework.data.domain.PageImpl<>(employeeResponses, pageable, total);
    }

    private void validateDepartment(String department) {
        if (department != null && !VALID_DEPARTMENTS.contains(department)) {
            throw new DepartmentValidationException("Department '" + department + "' is not recognized.");
        }
    }

    private void validateStatus(String status) {
        if (status != null && !VALID_STATUSES.contains(status)) {
            throw new DepartmentValidationException(
                    "Status '" + status + "' is not recognized. Allowed statuses: Active, Inactive, Resigned");
        }
    }

    private void validateSkills(List<SkillDto> skills) {
        for (SkillDto skill : skills) {
            if (skill.getProficiency() != null && !VALID_PROFICIENCIES.contains(skill.getProficiency())) {
                throw new DepartmentValidationException("Proficiency '" + skill.getProficiency()
                        + "' is not recognized. Allowed proficiencies: Beginner, Intermediate, Expert");
            }
            if (skill.getYearsOfExperience() != null && skill.getYearsOfExperience() < 0) {
                throw new DepartmentValidationException("Years of experience must be greater than or equal to 0");
            }
        }
    }

    private Employee convertToEntity(EmployeeRequest request) {
        List<Skill> skills = null;
        if (request.getSkills() != null) {
            skills = request.getSkills().stream()
                    .map(skillDto -> Skill.builder()
                            .skillName(skillDto.getSkillName())
                            .proficiency(skillDto.getProficiency())
                            .yearsOfExperience(skillDto.getYearsOfExperience())
                            .build())
                    .collect(Collectors.toList());
        }

        return Employee.builder()
                .employeeId(request.getEmployeeId())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .designation(request.getDesignation())
                .department(request.getDepartment())
                .status(request.getStatus())
                .skills(skills)
                .build();
    }

    private EmployeeResponse convertToResponse(Employee employee) {
        List<SkillDto> skillDtos = null;
        if (employee.getSkills() != null) {
            skillDtos = employee.getSkills().stream()
                    .map(skill -> SkillDto.builder()
                            .skillName(skill.getSkillName())
                            .proficiency(skill.getProficiency())
                            .yearsOfExperience(skill.getYearsOfExperience())
                            .build())
                    .collect(Collectors.toList());
        }

        return EmployeeResponse.builder()
                .employeeId(employee.getEmployeeId())
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .email(employee.getEmail())
                .phone(employee.getPhone())
                .designation(employee.getDesignation())
                .department(employee.getDepartment())
                .status(employee.getStatus())
                .skills(skillDtos)
                .build();
    }
}
