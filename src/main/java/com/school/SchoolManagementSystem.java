
package com.school;
import com.school.model.Student;
import com.school.service.StudentService;

public class SchoolManagementSystem {

    public static void main(String[] args) {
       Student student1 = new Student(
    101, "Rahim", 19,
    "rahim@gmail.com", "01700000000",
    "ST001", "CSE", "A"
);

StudentService studentService = new StudentService();

boolean result = studentService.addStudent(student1);

System.out.println("Operation successful: " + result);
    }
}
