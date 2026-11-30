
package com.school.model;

public class Teacher extends Person{
    private String teacherID;
    private String subject;
    private double salary;
    public Teacher(int id,String name,int age,String email,String phone,String teacherID,String subject,double salary)
    {
        super(id,name,age,email,phone);
        this.teacherID=teacherID;
        this.subject=subject;
        this.salary=salary;
    }
    public void setTeacherID(String teacherID)
{
    this.teacherID=teacherID;
}

public void setSubject(String subject)
{
    this.subject=subject;
}

public void setSalary(double salary)
{
    this.salary=salary;
}

public String getTeacherID()
{
    return teacherID;
}

public String getSubject()
{
    return subject;
}

public double getSalary()
{
    return salary;
}
@Override
public void displayDetails()
{
    super.displayDetails();

    System.out.println("Teacher ID: " + teacherID);
    System.out.println("Subject: " + subject);
    System.out.println("Salary: " + salary);
}
    
}
