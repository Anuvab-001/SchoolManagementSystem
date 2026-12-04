
package com.school.model;
import java.time.LocalDate;

public class Attendance {
  private String attendanceID;
  private Student assignedStudent;//association
  private AttendanceStatus status;
  private LocalDate date;//clock sync
  private Course assignedCourse;
  public Attendance(String attendanceID,Student assignedStudent, AttendanceStatus status,LocalDate date,Course assignedCourse)
  {
      this.attendanceID=attendanceID;
      this.assignedStudent=assignedStudent;
      this.status=status;
      this.date=date;
      this.assignedCourse=assignedCourse;
  }
  public void setAttendanceID(String attendanceID)
{
    this.attendanceID=attendanceID;
}

public void setAssignedStudent(Student assignedStudent)
{
    this.assignedStudent=assignedStudent;
}

public void setStatus(AttendanceStatus status)
{
    this.status=status;
}

public void setDate(LocalDate date)
{
    this.date=date;
}
public void setAssignedCourse(Course assignedCourse) {
    this.assignedCourse = assignedCourse;
}

public String getAttendanceID()
{
    return attendanceID;
}

public Student getAssignedStudent()
{
    return assignedStudent;
}

public AttendanceStatus getStatus()
{
    return status;
}

public LocalDate getDate()
{
    return date;
}
public Course getAssignedCourse() {
    return assignedCourse;
}
public void displayAttendanceDetails()
{
    System.out.println("Attendance ID: " + attendanceID);

    if (assignedStudent == null) {
        System.out.println("Student: Not Assigned");
        System.out.println("Student ID: Not Assigned");
    }
    else {
        System.out.println("Student: " + assignedStudent.getName());
        System.out.println("Student ID: " + assignedStudent.getStudentID());
    }

    System.out.println("Status: " + status);
    System.out.println("Date: " + date);

    if (assignedCourse == null) {
        System.out.println("Course: Not Assigned");
    }
    else {
        System.out.println("Course: " + assignedCourse.getCourseName());
    }
}
}
