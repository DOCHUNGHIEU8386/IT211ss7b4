package com.example.it211ss7b4.controller;

import com.example.elearning.service.CourseService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public String getCourse(
            @PathVariable Long id
    ) {

        return service.getCourseById(id);
    }
}