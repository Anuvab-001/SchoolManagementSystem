
package com.school;

import com.school.model.Student;
import com.school.service.StudentService;
import com.school.exception.InvalidAgeException;

public class StudentServiceTest {

    public static void main(String[] args) throws InvalidAgeException {

        StudentService service = new StudentService();

        Student s1 = new Student(
                0, "Student One", 20,
                "student1@test.com", "01711111111",
                "STU001", "CSE", "A"
        );

        Student s2 = new Student(
                0, "Student Two", 21,
                "student2@test.com", "01711111112",
                "STU002", "CSE", "A"
        );

        Student s3 = new Student(
                0, "Student Three", 20,
                "student3@test.com", "01711111113",
                "STU003", "CSE", "B"
        );

        Student s4 = new Student(
                0, "Student Four", 22,
                "student4@test.com", "01711111114",
                "STU004", "CSE", "B"
        );

        System.out.println("Adding test students...");

        System.out.println("STU001: " + service.addStudent(s1));
        System.out.println("STU002: " + service.addStudent(s2));
        System.out.println("STU003: " + service.addStudent(s3));
        System.out.println("STU004: " + service.addStudent(s4));
    }
}
