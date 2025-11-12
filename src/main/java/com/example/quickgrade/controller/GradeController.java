package com.example.quickgrade.controller;

import com.example.quickgrade.model.GradeEvent;
import com.example.quickgrade.service.GradePublisher;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/grades")
public class GradeController {

    private final GradePublisher gradePublisher;

    public GradeController(GradePublisher gradePublisher) {
        this.gradePublisher = gradePublisher;
    }

    @PostMapping("/send")
    public String sendGrade(@RequestBody GradeEvent gradeEvent) {
        gradePublisher.sendGrade(gradeEvent);
        return "Grade sent: " + gradeEvent;
    }
}
