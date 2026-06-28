package com.spring.demo.service;

import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public String generateResult() {

        int marks1 = 80;
        int marks2 = 90;
        int marks3 = 70;

        int total = marks1 + marks2 + marks3;

        ExpressionParser parser =
                new SpelExpressionParser();

        Double percentage = parser
                .parseExpression(total + "/3.0")
                .getValue(Double.class);

        System.out.println("Total Marks : " + total);
        System.out.println("Percentage : " + percentage);

        return "Result Generated Successfully";
    }
}