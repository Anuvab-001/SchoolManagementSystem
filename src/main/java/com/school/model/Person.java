
package com.school.model;

public class Person {
private int id;
private String name;
private int age;
private String email;
private String phone;
public Person(int id,String name,int age,String email,String phone)
{
    this.id=id;
    this.name=name;
    this.age=age;
    this.email=email;
    this.phone=phone;
}
public void setId(int id)
{
    this.id=id; 
}
public void setName(String name)
{
    this.name=name; 
}
public void setAge(int age)
{
    this.age=age; 
}
public void setEmail(String email)
{
    this.email=email; 
}
public void setPhone(String phone)
{
    this.phone=phone; 
}
public int getId()
{
    return id;
}
public String getName()
{
    return name;
}
public int getAge()
{
    return age;
}
public String getEmail()
{
    return email;
}
public String getPhone()
{
    return phone;
}
public void displayDetails()
{
    System.out.println("ID: " + id);
    System.out.println("Name: " + name);
    System.out.println("Age: " + age);
    System.out.println("Email: " + email);
    System.out.println("Phone: " + phone);
}
}
