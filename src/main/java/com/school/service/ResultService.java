
package com.school.service;
import com.school.model.Result;
import com.school.model.User;
import com.school.model.Teacher;
import com.school.model.Student;
import com.school.exception.InvalidMarksException;
public class ResultService {
    //database
    public boolean addResult(User currentUser, Result result) throws InvalidMarksException
    {
         //authentication
        if (currentUser == null) {
    System.out.println("Authentication required!");
    return false;
}
        //role
  if (currentUser.getRole() == null) {
            System.out.println("User role is not assigned!");
            return false;
        }
  
  //Authorization 
if (!currentUser.getRole().equalsIgnoreCase("ADMIN") &&
    !currentUser.getRole().equalsIgnoreCase("TEACHER")) {
    System.out.println("You are not authorized to add results!");
    return false;
}
 // Result validation
if (result == null) {
            System.out.println("Invalid result information!");
            return false;
        }
if (result.getResultID() == null ||
            result.getResultID().trim().isEmpty()) {

            System.out.println("Result ID cannot be empty!");
            return false;
        }

if (result.getAssignedStudent() == null) {
            System.out.println("A student must be assigned!");
            return false;
        }
if (result.getAssignedCourse() == null) {
            System.out.println("A course must be assigned!");
            return false;
        }
// Teacher authorization
if (currentUser.getRole().equalsIgnoreCase("TEACHER")) {

    if (!(currentUser.getLinkedPerson() instanceof Teacher)) {
        System.out.println("Teacher profile not linked!");
        return false;
    }

    Teacher loggedInTeacher =
            (Teacher) currentUser.getLinkedPerson();

    Teacher assignedTeacher =
            result.getAssignedCourse().getAssignedTeacher();

    if (loggedInTeacher.getTeacherID() == null ||
        assignedTeacher == null ||
        assignedTeacher.getTeacherID() == null ||
        !assignedTeacher.getTeacherID().equals(
                loggedInTeacher.getTeacherID())) {
                System.out.println("You can only manage results for your assigned courses!");
        return false;
    }
}

        if (!Double.isFinite(result.getMarks()) || result.getMarks() < 0 ||result.getMarks() > 100) {

    throw new InvalidMarksException(
        "Marks must be between 0 and 100!"
    );
}

        // Database insertion 
        return false;
    }
    //search
    public Result searchResult(User currentUser, String resultID)         
    {
        // Authentication
    if (currentUser == null) {
    System.out.println("Authentication required!");
    return null;
}
    //roll validcheck
    if (currentUser.getRole() == null) {
    System.out.println("User role is not assigned!");
    return null;
}
    
    // Authorization
    if (!currentUser.getRole().equalsIgnoreCase("ADMIN") &&
        !currentUser.getRole().equalsIgnoreCase("TEACHER") &&
        !currentUser.getRole().equalsIgnoreCase("STUDENT")) {

        System.out.println("You are not authorized to search results!");
        return null;
    }
    // Student profile validation
if (currentUser.getRole().equalsIgnoreCase("STUDENT")) {

    if (!(currentUser.getLinkedPerson() instanceof Student)) {
        System.out.println("Student profile not linked!");
        return null;
    }
}
    // Result ID validation

        if (resultID == null || resultID.trim().isEmpty()) {
        System.out.println("Result ID cannot be empty!");
        return null;
    }
     //database
     return null;
    }
   public boolean updateResult(User currentUser, Result result)
        throws InvalidMarksException
    {
        if (currentUser == null) {
    System.out.println("Authentication required!");
    return false;
}

if (currentUser.getRole() == null) {
    System.out.println("User role is not assigned!");
    return false;
}

if (!currentUser.getRole().equalsIgnoreCase("ADMIN") &&
    !currentUser.getRole().equalsIgnoreCase("TEACHER")) {

    System.out.println("You are not authorized to update results!");
    return false;
}
       if (result == null) {
        System.out.println("Invalid result information!");
        return false;
    }

    if (result.getResultID() == null ||
        result.getResultID().trim().isEmpty()) {
        System.out.println("Result ID cannot be empty!");
        return false;
    }

    if (result.getAssignedStudent() == null) {
        System.out.println("A student must be assigned!");
        return false;
    }

    if (result.getAssignedCourse() == null) {
        System.out.println("A course must be assigned!");
        return false;
    }
    // Teacher authorization
if (currentUser.getRole().equalsIgnoreCase("TEACHER")) {

    if (!(currentUser.getLinkedPerson() instanceof Teacher)) {
        System.out.println("Teacher profile not linked!");
        return false;
    }

    Teacher loggedInTeacher =
            (Teacher) currentUser.getLinkedPerson();

    Teacher assignedTeacher =
            result.getAssignedCourse().getAssignedTeacher();

    if (loggedInTeacher.getTeacherID() == null ||
        assignedTeacher == null ||
        assignedTeacher.getTeacherID() == null ||
        !assignedTeacher.getTeacherID().equals(
                loggedInTeacher.getTeacherID())) {

        System.out.println(
                "You can only update results for your assigned courses!");
        return false;
    }
}
    
//mark valid check
    if (!Double.isFinite(result.getMarks()) ||
    result.getMarks() < 0 ||
    result.getMarks() > 100) {

    throw new InvalidMarksException(
        "Marks must be between 0 and 100!"
    );
}

    // Database 
    return false; 
    }
    public boolean deleteResult(User currentUser, String resultID) {
     
        if (currentUser == null) {
    System.out.println("Authentication required!");
    return false;
}
    if (currentUser.getRole() == null) {
    System.out.println("User role is not assigned!");
    return false;
}
    if (!currentUser.getRole().equalsIgnoreCase("ADMIN")) {
    System.out.println("Only admin can delete results!");
    return false;
}
    if (resultID == null || resultID.trim().isEmpty()) {
        System.out.println("Result ID cannot be empty!");
        return false;
    }

    // Database deletion 
    return false;
}
 public String calculateGrade(double marks)
 {
    if (!Double.isFinite(marks) || marks < 0 || marks > 100) {
    return "Invalid Marks";
}
       else if(marks>=80) {
        return "A+";
    }
    else if(marks>=70) {
        return "A";
    }
    else if(marks>=60) {
        return "A-";
    }
    else if(marks>=50) {
        return "B";
    }
    else if(marks>=40) {
        return "C";
    }
    else if(marks>=33) {
        return "D";
    }
    else {
        return "F";
    }
 }
 public double calculateGradePoint(double marks)
 {
   if (!Double.isFinite(marks) || marks < 0 || marks > 100) {
    return -1;
}
    else if (marks >= 80) {
        return 5.00;
    }
    else if (marks >= 70) {
        return 4.00;
    }
    else if (marks >= 60) {
        return 3.50;
    }
    else if (marks >= 50) {
        return 3.00;
    }
    else if (marks >= 40) {
        return 2.00;
    }
    else if (marks >= 33) {
        return 1.00;
    }
    else {
        return 0.00;
    } 
 }
}
