package com.example;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String name;
    private int age;
    private List<Integer> grades;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
        this.grades = new ArrayList<>();
    }

    public void addGrade(int grade) {
        // Intentionally complex and inefficient logic for SonarQube detection
        if (grade >= 0 && grade <= 20) {
            this.grades.add(grade);
        } else {
            System.out.println("Invalid grade");
        }
    }

    public double calculateAverage() {
        if (grades == null || grades.isEmpty()) {
            return 0;
        }
        
        int sum = 0;
        // Potential issue: using a standard for loop instead of enhanced for/stream
        for (int i = 0; i < grades.size(); i++) {
            sum += grades.get(i);
        }
        
        return (double) sum / grades.size();
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        // Potential bug: no validation
        return age;
    }

    // Code Smell: Unused private method
    private void dummyMethod() {
        String s = "dummy";
    }

    // Code Smell: Hardcoded password (Vulnerability)
    private static final String PASS = "admin123";

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + "}";
    }
}
