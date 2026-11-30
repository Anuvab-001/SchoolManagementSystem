
package com.school.model;

public class Student extends Person {
    private String studentID;
    private String className;
    private String section;
    public Student(int id,String name,int age,String email,String phone,String studentID,String className,String section)
    {
        super(id,name,age,email,phone);
        this.studentID=studentID;
        this.className=className;
        this.section=section;
    }
    public void setStudentID(String studentID)
    {
        this.studentID=studentID;       
    }
    public void setClassName(String className)
    {
        this.className=className;       
    }
    public void setSection(String section)
    {
        this.section=section;       
    }
    public String getStudentID()
    {
        return studentID;
    }
    public String getclassName()
    {
        return className;
    }
    public String getsection()
    {
        return section;
    }
    @Override
public void displayDetails()
{
    super.displayDetails();

    System.out.println("Student ID: " + studentID);
    System.out.println("Class: " + className);
    System.out.println("Section: " + section);
}
}
