
package com.school.service;
import com.school.model.Course;
public class CourseService {
    // Database needed
    public boolean addCourse(Course course)
    {
        if(course==null)
        {
            System.out.println("Invalid course information!");
            return false;
        }
        if(course.getCourseID()==null ||course.getCourseID().trim().isEmpty())
        {
            System.out.println("Course ID cannot be empty!");
            return false;
        }
        if(course.getCourseName()==null ||
            course.getCourseName().trim().isEmpty()) {
            System.out.println("Course name cannot be empty!");
            return false;
        }
        if(course.getAssignedTeacher()==null)
        {
            System.out.println("A teacher must be assigned!");
            return false;
        }
        //database
        return false;
    }
    public Course  searchCourse(String courseID)
    {
      if(courseID==null||courseID.trim().isEmpty())
      {
          System.out.println("Course ID cannot be empty!");
          return null;
      }
      //database search
      return null;
    }
    public boolean updateCourse(Course course)
    {
       if (course == null) {
        System.out.println("Invalid course information!");
        return false;
    } 
        if (course.getCourseID() == null ||
        course.getCourseID().trim().isEmpty()) {
        System.out.println("Course ID cannot be empty!");
        return false;
    }

    if (course.getCourseName() == null ||
        course.getCourseName().trim().isEmpty()) {
        System.out.println("Course name cannot be empty!");
        return false;
    }
    if(course.getAssignedTeacher() == null)
    {
      System.out.println("A teacher must be assigned!");
      return false;
    }
    //databse
    return false;
    }
    public boolean deleteCourse(String courseID) {

    if (courseID == null || courseID.trim().isEmpty()) {
        System.out.println("Course ID cannot be empty!");
        return false;
    }

    // database 
    return false;
}
}
