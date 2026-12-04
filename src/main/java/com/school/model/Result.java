
package com.school.model;

public class Result {
private String resultID;
private Student assignedStudent;
private Course assignedCourse;
private double marks;
public Result(String resultID, Student assignedStudent, Course assignedCourse, double marks)
{
  this.resultID = resultID;
  this.assignedStudent = assignedStudent;
  this.assignedCourse = assignedCourse;
  this.marks = marks;
}
public void setResultID(String resultID)
{
    this.resultID = resultID;
}

public void setAssignedStudent(Student assignedStudent)
{
    this.assignedStudent = assignedStudent;
}

public void setAssignedCourse(Course assignedCourse)
{
    this.assignedCourse = assignedCourse;
}

public void setMarks(double marks)
{
    this.marks = marks;
}

public String getResultID()
{
    return resultID;
}

public Student getAssignedStudent()
{
    return assignedStudent;
}

public Course getAssignedCourse()
{
    return assignedCourse;
}

public double getMarks()
{
    return marks;
}
public void displayResultDetails()
{
    System.out.println("Result ID: " + resultID);

    if (assignedStudent == null) {
        System.out.println("Student: Not Assigned");
    }
    else {
        System.out.println("Student: " + assignedStudent.getName());
    }

    if (assignedCourse == null) {
        System.out.println("Course: Not Assigned");
    }
    else {
        System.out.println("Course: " + assignedCourse.getCourseName());
    }

    System.out.println("Marks: " + marks);
}
}
