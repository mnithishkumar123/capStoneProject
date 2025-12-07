package com.comcubs.capStoneProject.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Skill {
    private String skillName;
    private String proficiency; // Beginner, Intermediate, Expert
    private Integer yearsOfExperience;
}
