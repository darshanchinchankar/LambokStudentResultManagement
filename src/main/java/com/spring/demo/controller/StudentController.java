package com.spring.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.demo.service.StudentService;

@RestController
public class StudentController {

    @Autowired
    StudentService service;

    @GetMapping("/result")
    public String displayResult() {

        return service.generateResult();
    }
}