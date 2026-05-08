package com.karthi.springsms11.controller;

import com.karthi.springsms11.model.Student;
import com.karthi.springsms11.repo.StudentRepo;
import com.karthi.springsms11.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@CrossOrigin
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/students")
    public void saveStudents(@RequestBody Student student) {
        studentService.saveStudent(student);
    }

    @GetMapping("/students")
    public List<Student> getStudents() {
        return studentService.getAllStudents();
    }

//    2


}
