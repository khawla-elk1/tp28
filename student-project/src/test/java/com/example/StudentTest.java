package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class StudentTest {

    @Test
    public void testCalculateAverage() {
        Student student = new Student("Alice", 20);
        student.addGrade(15);
        student.addGrade(10);
        assertEquals(12.5, student.calculateAverage(), 0.01);
    }

    @Test
    public void testEmptyGrades() {
        Student student = new Student("Bob", 22);
        assertEquals(0, student.calculateAverage(), 0.01);
    }
}
