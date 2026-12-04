
package com.school;

import com.school.model.*;
import com.school.service.ResultService;
import com.school.exception.InvalidMarksException;

public class SchoolManagementSystem {

    public static void main(String[] args) {

        System.out.println("School Management System Started!");

        // Create ADMIN
        User admin = new User(
            "U001", "admin", "12345", "ADMIN"
        );

        // Create Student
        Student student = new Student(
            1, "Rahim", 20, "rahim@gmail.com",
            "01700000000", "S001", "CSE", "A"
        );

        // Create Course
        Course course = new Course(
            "C001", "Java OOP", null
        );

        // Create ResultService
        ResultService resultService = new ResultService();

        // =================================
        // ADD RESULT - INVALID MARKS TEST
        // =================================

        System.out.println("\n===== ADD INVALID MARKS TEST =====");

        Result invalidResult = new Result(
            "R001", student, course, 105
        );

        try {
            boolean status = resultService.addResult(admin, invalidResult);
            System.out.println("Result: " + status);
        }
        catch (InvalidMarksException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // =================================
        // ADD RESULT - VALID MARKS TEST
        // =================================

        System.out.println("\n===== ADD VALID MARKS TEST =====");

        Result validResult = new Result(
            "R002", student, course, 85
        );

        try {
            boolean status = resultService.addResult(admin, validResult);
            System.out.println("Result: " + status);
        }
        catch (InvalidMarksException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // =================================
        // UPDATE RESULT - INVALID MARKS TEST
        // =================================

        System.out.println("\n===== UPDATE INVALID MARKS TEST =====");

        Result invalidUpdate = new Result(
            "R003", student, course, -10
        );

        try {
            boolean status = resultService.updateResult(admin, invalidUpdate);
            System.out.println("Result: " + status);
        }
        catch (InvalidMarksException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // =================================
        // UPDATE RESULT - VALID MARKS TEST
        // =================================

        System.out.println("\n===== UPDATE VALID MARKS TEST =====");

        Result validUpdate = new Result(
            "R004", student, course, 90
        );

        try {
            boolean status = resultService.updateResult(admin, validUpdate);
            System.out.println("Result: " + status);
        }
        catch (InvalidMarksException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // =================================
        // GRADE CALCULATION TEST
        // =================================

        System.out.println("\n===== GRADE CALCULATION TEST =====");

        System.out.println("Marks: 85");
        System.out.println("Grade: " +
            resultService.calculateGrade(85));

        System.out.println("Grade Point: " +
            resultService.calculateGradePoint(85));

        System.out.println("\nProgram continues...");
    }
}
