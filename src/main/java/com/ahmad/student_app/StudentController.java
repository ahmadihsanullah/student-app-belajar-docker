package com.ahmad.student_app;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class StudentController {

    @Autowired
    private StudentRepo studentRepo;

    @GetMapping("/getStudents")
    public List<Student> getStudents() {
        return studentRepo.findAll();
    }
    
    
}
