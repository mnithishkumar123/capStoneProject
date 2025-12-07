package com.comcubs.capStoneProject.config;

import com.comcubs.capStoneProject.entity.Employee;
import com.comcubs.capStoneProject.entity.Skill;
import com.comcubs.capStoneProject.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;

    @Override
    public void run(String... args) {
        if (employeeRepository.count() == 0) {
            log.info("Seeding database with sample employee data...");
            seedEmployees();
            log.info("Database seeding completed!");
        } else {
            log.info("Database already contains data. Skipping seed.");
        }
    }

    private void seedEmployees() {
        List<Employee> employees = Arrays.asList(
                Employee.builder()
                        .employeeId("EMP1001")
                        .firstName("Rahul")
                        .lastName("Sharma")
                        .email("rahul.sharma@test.com")
                        .phone("9876543210")
                        .designation("Software Engineer")
                        .department("IT")
                        .status("Active")
                        .skills(Arrays.asList(
                                Skill.builder().skillName("Java").proficiency("Expert").yearsOfExperience(3).build(),
                                Skill.builder().skillName("Spring Boot").proficiency("Expert").yearsOfExperience(2)
                                        .build(),
                                Skill.builder().skillName("MongoDB").proficiency("Intermediate").yearsOfExperience(1)
                                        .build()))
                        .build(),

                Employee.builder()
                        .employeeId("EMP1002")
                        .firstName("Priya")
                        .lastName("Patel")
                        .email("priya.patel@test.com")
                        .phone("9876543211")
                        .designation("Senior Software Engineer")
                        .department("IT")
                        .status("Active")
                        .skills(Arrays.asList(
                                Skill.builder().skillName("Java").proficiency("Expert").yearsOfExperience(5).build(),
                                Skill.builder().skillName("Microservices").proficiency("Expert").yearsOfExperience(3)
                                        .build(),
                                Skill.builder().skillName("Docker").proficiency("Intermediate").yearsOfExperience(2)
                                        .build()))
                        .build(),

                Employee.builder()
                        .employeeId("EMP1003")
                        .firstName("Amit")
                        .lastName("Kumar")
                        .email("amit.kumar@test.com")
                        .phone("9876543212")
                        .designation("HR Manager")
                        .department("HR")
                        .status("Active")
                        .skills(Arrays.asList(
                                Skill.builder().skillName("Recruitment").proficiency("Expert").yearsOfExperience(6)
                                        .build(),
                                Skill.builder().skillName("Employee Relations").proficiency("Expert")
                                        .yearsOfExperience(5).build(),
                                Skill.builder().skillName("HR Analytics").proficiency("Intermediate")
                                        .yearsOfExperience(2).build()))
                        .build(),

                Employee.builder()
                        .employeeId("EMP1004")
                        .firstName("Sneha")
                        .lastName("Reddy")
                        .email("sneha.reddy@test.com")
                        .phone("9876543213")
                        .designation("Finance Analyst")
                        .department("Finance")
                        .status("Active")
                        .skills(Arrays.asList(
                                Skill.builder().skillName("Financial Analysis").proficiency("Expert")
                                        .yearsOfExperience(4).build(),
                                Skill.builder().skillName("Excel").proficiency("Expert").yearsOfExperience(5).build(),
                                Skill.builder().skillName("SAP").proficiency("Intermediate").yearsOfExperience(2)
                                        .build()))
                        .build(),

                Employee.builder()
                        .employeeId("EMP1005")
                        .firstName("Rajesh")
                        .lastName("Singh")
                        .email("rajesh.singh@test.com")
                        .phone("9876543214")
                        .designation("Admin Executive")
                        .department("Admin")
                        .status("Active")
                        .skills(Arrays.asList(
                                Skill.builder().skillName("Office Management").proficiency("Expert")
                                        .yearsOfExperience(3).build(),
                                Skill.builder().skillName("Vendor Management").proficiency("Intermediate")
                                        .yearsOfExperience(2).build()))
                        .build(),

                Employee.builder()
                        .employeeId("EMP1006")
                        .firstName("Anjali")
                        .lastName("Verma")
                        .email("anjali.verma@test.com")
                        .phone("9876543215")
                        .designation("Software Engineer")
                        .department("IT")
                        .status("Active")
                        .skills(Arrays.asList(
                                Skill.builder().skillName("Python").proficiency("Expert").yearsOfExperience(2).build(),
                                Skill.builder().skillName("React").proficiency("Intermediate").yearsOfExperience(1)
                                        .build(),
                                Skill.builder().skillName("Node.js").proficiency("Beginner").yearsOfExperience(0)
                                        .build()))
                        .build(),

                Employee.builder()
                        .employeeId("EMP1007")
                        .firstName("Vikram")
                        .lastName("Malhotra")
                        .email("vikram.malhotra@test.com")
                        .phone("9876543216")
                        .designation("Lead Engineer")
                        .department("IT")
                        .status("Active")
                        .skills(Arrays.asList(
                                Skill.builder().skillName("Java").proficiency("Expert").yearsOfExperience(7).build(),
                                Skill.builder().skillName("Architecture").proficiency("Expert").yearsOfExperience(4)
                                        .build(),
                                Skill.builder().skillName("AWS").proficiency("Expert").yearsOfExperience(3).build()))
                        .build(),

                Employee.builder()
                        .employeeId("EMP1008")
                        .firstName("Meera")
                        .lastName("Joshi")
                        .email("meera.joshi@test.com")
                        .phone("9876543217")
                        .designation("HR Executive")
                        .department("HR")
                        .status("Inactive")
                        .skills(Arrays.asList(
                                Skill.builder().skillName("Training & Development").proficiency("Intermediate")
                                        .yearsOfExperience(2).build(),
                                Skill.builder().skillName("Performance Management").proficiency("Beginner")
                                        .yearsOfExperience(1).build()))
                        .build(),

                Employee.builder()
                        .employeeId("EMP1009")
                        .firstName("Ravi")
                        .lastName("Gupta")
                        .email("ravi.gupta@test.com")
                        .phone("9876543218")
                        .designation("Accountant")
                        .department("Finance")
                        .status("Active")
                        .skills(Arrays.asList(
                                Skill.builder().skillName("Accounting").proficiency("Expert").yearsOfExperience(5)
                                        .build(),
                                Skill.builder().skillName("Tally").proficiency("Expert").yearsOfExperience(4).build()))
                        .build(),

                Employee.builder()
                        .employeeId("EMP1010")
                        .firstName("Kavita")
                        .lastName("Sharma")
                        .email("kavita.sharma@test.com")
                        .phone("9876543219")
                        .designation("Admin Assistant")
                        .department("Admin")
                        .status("Resigned")
                        .skills(Arrays.asList(
                                Skill.builder().skillName("Documentation").proficiency("Intermediate")
                                        .yearsOfExperience(2).build()))
                        .build());

        employeeRepository.saveAll(employees);
        log.info("Inserted {} employees into the database", employees.size());
    }
}
