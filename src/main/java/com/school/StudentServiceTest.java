package com.school;

import com.school.service.StudentService;

public class StudentServiceTest {

    public static void main(String[] args) {

        StudentService service = new StudentService();

        boolean deleted = service.deleteStudent("STU001");

        if (deleted) {
            System.out.println("Delete test passed!");
        } else {
            System.out.println("Delete test failed!");
        }
    }
}