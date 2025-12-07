package com.comcubs.capStoneProject.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SkillDto {
    @NotBlank(message = "Skill name cannot be blank")
    private String skillName;

    @NotBlank(message = "Proficiency cannot be blank")
    @Pattern(regexp = "Beginner|Intermediate|Expert", message = "Proficiency must be Beginner, Intermediate, or Expert")
    private String proficiency;

    @Min(value = 0, message = "Years of experience must be greater than or equal to 0")
    private Integer yearsOfExperience;
}
