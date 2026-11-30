
package com.school.service;
import com.school.model.Student;
public class StudentService {
    //database needed
    public boolean addStudent(Student student) {

    if (student == null) {
        System.out.println("Invalid student information!");
        return false;
    }

    if (student.getStudentID() == null ||
        student.getStudentID().trim().isEmpty()) {
        System.out.println("Student ID cannot be empty!");
        return false;
    }

    if (student.getName() == null ||
        student.getName().trim().isEmpty()) {
        System.out.println("Student name cannot be empty!");
        return false;
    }

    System.out.println("Student information validated successfully!");
    return true;
}
    public Student searchStudent(String studentID) {

    if (studentID == null || studentID.trim().isEmpty()) {
        System.out.println("Student ID cannot be empty!");
        return null;
    }
    // database needed
    return null;    
}
    public boolean updateStudent(Student student) {
    if (student == null) {
        System.out.println("Invalid student information!");
        return false;
    }
    if (student.getStudentID() == null ||
        student.getStudentID().trim().isEmpty()) {
        System.out.println("Student ID cannot be empty!");
        return false;
    }
    // Database update needed
    return false;
}
    public boolean deleteStudent(String studentID) {

    if (studentID == null || studentID.trim().isEmpty()) {
        System.out.println("Student ID cannot be empty!");
        return false;
    }

    // Database deletion needed

    return false;
}
}
