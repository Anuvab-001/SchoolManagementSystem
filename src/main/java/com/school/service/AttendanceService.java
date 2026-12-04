
package com.school.service;
import com.school.model.Attendance;
import com.school.model.User;
import com.school.model.Teacher;
import com.school.exception.InvalidAttendanceException;
public class AttendanceService {
    
    // Database needed
     public boolean addAttendance(User currentUser, Attendance attendance)throws InvalidAttendanceException
     {
         // Authentication check
if (currentUser == null) {
    System.out.println("Authentication required!");
    return false;
}

// Role check
if (currentUser.getRole() == null) {
    System.out.println("User role is not assigned!");
    return false;
}

// Only ADMIN and TEACHER can add attendance
if (!currentUser.getRole().equalsIgnoreCase("ADMIN") &&
    !currentUser.getRole().equalsIgnoreCase("TEACHER")) {

    System.out.println("Access denied!");
    return false;
}
         if (attendance == null) {
    throw new InvalidAttendanceException(
        "Invalid attendance information!");
}
         if (attendance.getAttendanceID() == null ||
    attendance.getAttendanceID().trim().isEmpty()) {

    throw new InvalidAttendanceException(
        "Attendance ID cannot be empty!"
    );
         }

       if (attendance.getAssignedStudent() == null) {
    throw new InvalidAttendanceException("A student must be assigned!");
}
        if (attendance.getAssignedCourse() == null) {
    throw new InvalidAttendanceException("A course must be assigned!");
}
        
       if (attendance.getStatus() == null) {
    throw new InvalidAttendanceException("Attendance status cannot be empty!");
}

        if (attendance.getDate() == null) {throw new InvalidAttendanceException(
        "Attendance date cannot be empty!");
}
        // Teacher authorization
if (currentUser.getRole().equalsIgnoreCase("TEACHER")) {

    if (!(currentUser.getLinkedPerson() instanceof Teacher)) {
        System.out.println("Invalid teacher account!");
        return false;
    }

    Teacher loggedInTeacher =
            (Teacher) currentUser.getLinkedPerson();

    Teacher assignedTeacher =
            attendance.getAssignedCourse().getAssignedTeacher();

    if (assignedTeacher == null ||
        loggedInTeacher.getTeacherID() == null ||
        assignedTeacher.getTeacherID() == null ||
        !loggedInTeacher.getTeacherID().equals(
            assignedTeacher.getTeacherID())) {

        System.out.println("You can only manage attendance for your assigned courses!");
        return false;
    }
}

        // Database needed
        return false;
    }
     public Attendance searchAttendance(User currentUser, String attendanceID) throws InvalidAttendanceException {
         // Authentication check
if (currentUser == null) {
    System.out.println("Authentication required!");
    return null;
}

// Role check
if (currentUser.getRole() == null) {
    System.out.println("User role is not assigned!");
    return null;
}

// Only ADMIN, TEACHER and STUDENT can search
if (!currentUser.getRole().equalsIgnoreCase("ADMIN") &&
    !currentUser.getRole().equalsIgnoreCase("TEACHER") &&
    !currentUser.getRole().equalsIgnoreCase("STUDENT")) {

    System.out.println("Access denied!");
    return null;
}

   if (attendanceID == null || attendanceID.trim().isEmpty()) {
    throw new InvalidAttendanceException("Attendance ID cannot be empty!");
}

    // Database search 
    return null;
}  
     
     //updateattendace

public boolean updateAttendance(
        User currentUser, Attendance attendance)
        throws InvalidAttendanceException {

    // Authentication check
    if (currentUser == null) {
        System.out.println("Authentication required!");
        return false;
    }

    // Role check
    if (currentUser.getRole() == null) {
        System.out.println("User role is not assigned!");
        return false;
    }

    // Only ADMIN and TEACHER can update attendance
    if (!currentUser.getRole().equalsIgnoreCase("ADMIN") &&
        !currentUser.getRole().equalsIgnoreCase("TEACHER")) {

        System.out.println("Access denied!");
        return false;
    }

    // Attendance validation
    if (attendance == null) {
        throw new InvalidAttendanceException(
            "Invalid attendance information!"
        );
    }

    if (attendance.getAttendanceID() == null ||
        attendance.getAttendanceID().trim().isEmpty()) {

        throw new InvalidAttendanceException(
            "Attendance ID cannot be empty!"
        );
    }

    if (attendance.getAssignedStudent() == null) {
        throw new InvalidAttendanceException(
            "A student must be assigned!"
        );
    }

    if (attendance.getAssignedCourse() == null) {
        throw new InvalidAttendanceException(
            "A course must be assigned!"
        );
    }

    if (attendance.getStatus() == null) {
        throw new InvalidAttendanceException(
            "Attendance status cannot be empty!"
        );
    }

    if (attendance.getDate() == null) {
        throw new InvalidAttendanceException(
            "Attendance date cannot be empty!"
        );
    }

    // Teacher authorization
    if (currentUser.getRole().equalsIgnoreCase("TEACHER")) {

        if (!(currentUser.getLinkedPerson() instanceof Teacher)) {
            System.out.println("Invalid teacher account!");
            return false;
        }

        Teacher loggedInTeacher =
                (Teacher) currentUser.getLinkedPerson();

        Teacher assignedTeacher =
                attendance.getAssignedCourse().getAssignedTeacher();

        if (assignedTeacher == null ||
            loggedInTeacher.getTeacherID() == null ||
            assignedTeacher.getTeacherID() == null ||
            !loggedInTeacher.getTeacherID().equals(
                assignedTeacher.getTeacherID())) {

            System.out.println(
                "You can only manage attendance for your assigned courses!"
            );
            return false;
        }
    }

    // Database update needed
    return false;
}

      public boolean deleteAttendance(User currentUser, String attendanceID)throws InvalidAttendanceException
      {
          // Authentication check
if (currentUser == null) {
    System.out.println("Authentication required!");
    return false;
}

// Role check
if (currentUser.getRole() == null) {
    System.out.println("User role is not assigned!");
    return false;
}

// Only ADMIN can delete attendance
if (!currentUser.getRole().equalsIgnoreCase("ADMIN")) {
    System.out.println("Only administrators can delete attendance!");
    return false;
}
          if (attendanceID == null || attendanceID.trim().isEmpty()) {
    throw new InvalidAttendanceException("Attendance ID cannot be empty!");
}
          // Database deletion
          return false;
      }
      //attendance calc logic
      public double calculateAttendancePercentage(int presentClasses, int totalClasses) {

    if (presentClasses < 0 || totalClasses <= 0 ||
        presentClasses > totalClasses) {
        return -1;
    }

    return ((double) presentClasses / totalClasses) * 100;
}
}
