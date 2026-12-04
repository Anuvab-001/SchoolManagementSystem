

package com.school.service;

import com.school.model.Teacher;

public class TeacherService {

    // Database needed

   public boolean addTeacher(Teacher teacher) {

    // Null check
    if (teacher == null) {
        System.out.println("Invalid teacher information!");
        return false;
    }

    // Teacher ID validation
    if (teacher.getTeacherID() == null ||
        teacher.getTeacherID().trim().isEmpty()) {
        System.out.println("Teacher ID cannot be empty!");
        return false;
    }

    // Teacher name validation
    if (teacher.getName() == null ||
        teacher.getName().trim().isEmpty()) {
        System.out.println("Teacher name cannot be empty!");
        return false;
    }

    // Email validation
    if (teacher.getEmail() == null ||
        teacher.getEmail().trim().isEmpty()) {
        System.out.println("Teacher email cannot be empty!");
        return false;
    }

    // Phone validation
    if (teacher.getPhone() == null ||
        teacher.getPhone().trim().isEmpty()) {
        System.out.println("Teacher phone cannot be empty!");
        return false;
    }

    // Subject validation
    if (teacher.getSubject() == null ||
        teacher.getSubject().trim().isEmpty()) {
        System.out.println("Teacher subject cannot be empty!");
        return false;
    }

    // Salary validation
    if (!Double.isFinite(teacher.getSalary()) ||
        teacher.getSalary() < 0) {
        System.out.println("Invalid teacher salary!");
        return false;
    }

    // Database insertion needed
    return false;
}

    public Teacher searchTeacher(String teacherID) {

        if (teacherID == null || teacherID.trim().isEmpty()) {
            System.out.println("Teacher ID cannot be empty!");
            return null;
        }
        // Database search needed
        return null;
    }

    
public boolean updateTeacher(Teacher teacher) {

    // Null check
    if (teacher == null) {
        System.out.println("Invalid teacher information!");
        return false;
    }

    // Teacher ID validation
    if (teacher.getTeacherID() == null ||
        teacher.getTeacherID().trim().isEmpty()) {
        System.out.println("Teacher ID cannot be empty!");
        return false;
    }

    // Teacher name validation
    if (teacher.getName() == null ||
        teacher.getName().trim().isEmpty()) {
        System.out.println("Teacher name cannot be empty!");
        return false;
    }

    // Email validation
    if (teacher.getEmail() == null ||
        teacher.getEmail().trim().isEmpty()) {
        System.out.println("Teacher email cannot be empty!");
        return false;
    }

    // Phone validation
    if (teacher.getPhone() == null ||
        teacher.getPhone().trim().isEmpty()) {
        System.out.println("Teacher phone cannot be empty!");
        return false;
    }

    // Subject validation
    if (teacher.getSubject() == null ||
        teacher.getSubject().trim().isEmpty()) {
        System.out.println("Teacher subject cannot be empty!");
        return false;
    }

    // Salary validation
    if (!Double.isFinite(teacher.getSalary()) ||
        teacher.getSalary() < 0) {
        System.out.println("Invalid teacher salary!");
        return false;
    }

    // Database update needed
    return false;
}
public boolean deleteTeacher(String teacherID) {
    if (teacherID == null || teacherID.trim().isEmpty()) {
        System.out.println("Teacher ID cannot be empty!");
        return false;
    }

    // Database deletion needed
    return false;
}
}

