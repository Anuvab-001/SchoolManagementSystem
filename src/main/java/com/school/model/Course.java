
package com.school.model;


public class Course {
    private String courseID;
    private String courseName;
    //Association used 
    private Teacher assignedTeacher;
    public Course(String courseID, String courseName, Teacher assignedTeacher)
    {
        this.courseID=courseID;
        this.courseName=courseName;
        this.assignedTeacher=assignedTeacher;
    }
    public void setCourseID(String courseID)
    {
        this.courseID=courseID;
    }
    public void setCourseName(String courseName)
    {
        this.courseName=courseName;
    }
    public void setAssignedTeacher(Teacher assignedTeacher)
    {
        this.assignedTeacher=assignedTeacher;
    }
    public String getCourseID()
{
    return courseID;
}

public String getCourseName()
{
    return courseName;
}

public Teacher getAssignedTeacher()
{
    return assignedTeacher;
}
public void displayCourseDetails()
{
    System.out.println("Course ID: " + courseID);
    System.out.println("Course Name: " + courseName);

    if (assignedTeacher == null) {
        System.out.println("Assigned Teacher: Not Assigned");
    }
    else {
        System.out.println("Assigned Teacher: " + assignedTeacher.getName());
    }
}
}
