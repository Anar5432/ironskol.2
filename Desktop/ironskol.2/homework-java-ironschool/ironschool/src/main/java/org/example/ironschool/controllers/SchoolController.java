package org.example.ironschool.controllers;

import org.example.ironschool.models.Course;
import org.example.ironschool.models.Student;
import org.example.ironschool.models.Teacher;
import org.example.ironschool.services.SchoolService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
public class SchoolController {

    private final SchoolService schoolService;

    public SchoolController(SchoolService schoolService) {
        this.schoolService = schoolService;
    }


    @GetMapping("/students")
    public Collection<Student> viewStudents() {
        return schoolService.getAllStudents();
    }

    @GetMapping("/courses")
    public Collection<Course> viewCourses() {
        return schoolService.getAllCourses();
    }

    @GetMapping("/teachers")
    public Collection<Teacher> viewTeachers() {
        return schoolService.getAllTeachers();
    }

    @GetMapping("/profit")
    public String viewProfit() {
        return "Total Profit: $" + schoolService.calculateProfit();
    }
}
