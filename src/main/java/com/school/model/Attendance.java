
package com.school.model;
import java.time.LocalDate;

public class Attendance {
  private String attendanceID;
  private Student assignedStudent;//association
  private String status;
  private LocalDate date;//clock sync
  public Attendance(String attendanceID,Student assignedStudent, String status,LocalDate date)
  {
      this.attendanceID=attendanceID;
      this.assignedStudent=assignedStudent;
      this.status=status;
      this.date=date;
  }
  public void setAttendanceID(String attendanceID)
{
    this.attendanceID=attendanceID;
}

public void setAssignedStudent(Student assignedStudent)
{
    this.assignedStudent=assignedStudent;
}

public void setStatus(String status)
{
    this.status=status;
}

public void setDate(LocalDate date)
{
    this.date=date;
}

public String getAttendanceID()
{
    return attendanceID;
}

public Student getAssignedStudent()
{
    return assignedStudent;
}

public String getStatus()
{
    return status;
}

public LocalDate getDate()
{
    return date;
}
public void displayAttendanceDetails()
{
    System.out.println("Attendance ID: " + attendanceID);
    System.out.println("Student: " + assignedStudent.getName());
    System.out.println("Student ID: " + assignedStudent.getStudentID());
    System.out.println("Status: " + status);
    System.out.println("Date: " + date);
}
}
