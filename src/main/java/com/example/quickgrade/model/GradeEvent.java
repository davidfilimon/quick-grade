package com.example.quickgrade.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GradeEvent {
    private String studentCode;
    private String courseCode;
    private Double grade;
}
