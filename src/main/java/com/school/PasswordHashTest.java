package com.school;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordHashTest {

    public static void main(String[] args) {

        String adminPassword = "AdminTest123";
        String teacherPassword = "TeacherTest123";
        String studentPassword = "StudentTest123";

        System.out.println("ADMIN: " +
                BCrypt.hashpw(adminPassword, BCrypt.gensalt()));

        System.out.println("TEACHER: " +
                BCrypt.hashpw(teacherPassword, BCrypt.gensalt()));

        System.out.println("STUDENT: " +
       
                BCrypt.hashpw(studentPassword, BCrypt.gensalt()));
        System.out.println(
    BCrypt.hashpw("MissingTest123", BCrypt.gensalt())
);
    }
    
    
}