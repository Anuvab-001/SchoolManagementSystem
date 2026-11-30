
package com.school.service;
import com.school.model.Attendance;


public class AttendanceService {
    // Database needed
     public boolean addAttendance(Attendance attendance)
     {
         if (attendance == null) {
            System.out.println("Invalid attendance information!");
            return false;
        }
         if (attendance.getAttendanceID() == null ||
            attendance.getAttendanceID().trim().isEmpty()) {
            System.out.println("Attendance ID cannot be empty!");
            return false;
        }

        if (attendance.getAssignedStudent() == null) {
            System.out.println("A student must be assigned!");
            return false;
        }
        
        if (attendance.getStatus() == null ||
            attendance.getStatus().trim().isEmpty()) {
            System.out.println("Attendance status cannot be empty!");
            return false;
        }

        if (attendance.getDate() == null) {
            System.out.println("Attendance date cannot be empty!");
            return false;
        }

        // Database needed
        return false;
    }
      public Attendance searchAttendance(String attendanceID) {

    if (attendanceID == null || attendanceID.trim().isEmpty()) {
        System.out.println("Attendance ID cannot be empty!");
        return null;
    }

    // Database search 
    return null;
}  
      public boolean updateAttendance(Attendance attendance) {

    if (attendance == null) {
        System.out.println("Invalid attendance information!");
        return false;
    }

    if (attendance.getAttendanceID() == null ||
        attendance.getAttendanceID().trim().isEmpty()) {
        System.out.println("Attendance ID cannot be empty!");
        return false;
    }

    if (attendance.getAssignedStudent() == null) {
        System.out.println("A student must be assigned!");
        return false;
    }

    if (attendance.getStatus() == null ||
        attendance.getStatus().trim().isEmpty()) {
        System.out.println("Attendance status cannot be empty!");
        return false;
    }

    if (attendance.getDate() == null) {
        System.out.println("Attendance date cannot be empty!");
        return false;
    }

    // Database update needed
    return false;
}
      public boolean deleteAttendance(String attendanceID)
      {
          if(attendanceID==null||attendanceID.trim().isEmpty())
          {
              System.out.println("Attendance ID cannot be empty!");
              return false;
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
