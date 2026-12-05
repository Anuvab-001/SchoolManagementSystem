
package com.school.service;

import com.school.model.Course;
import com.school.model.Teacher;
import com.school.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
public class CourseService {
    // Database needed
    
public boolean addCourse(Course course) {

    // Null check
    if (course == null) {
        System.out.println("Invalid course information!");
        return false;
    }

    // Course ID validation
    if (course.getCourseID() == null ||
        course.getCourseID().trim().isEmpty()) {
        System.out.println("Course ID cannot be empty!");
        return false;
    }

    // Course name validation
    if (course.getCourseName() == null ||
        course.getCourseName().trim().isEmpty()) {
        System.out.println("Course name cannot be empty!");
        return false;
    }

    // Assigned teacher validation
    if (course.getAssignedTeacher() == null) {
        System.out.println("A teacher must be assigned!");
        return false;
    }

    if (course.getAssignedTeacher().getTeacherID() == null ||
        course.getAssignedTeacher().getTeacherID().trim().isEmpty()) {
        System.out.println("Invalid assigned teacher!");
        return false;
    }

    String sql = "INSERT INTO courses "
            + "(course_id, course_name, teacher_id) "
            + "SELECT ?, ?, id FROM teachers WHERE teacher_id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, course.getCourseID().trim());
        statement.setString(2, course.getCourseName().trim());
        statement.setString(3,
                course.getAssignedTeacher().getTeacherID().trim());

        int rowsInserted = statement.executeUpdate();

        if (rowsInserted == 1) {
            System.out.println("Course added successfully!");
            return true;
        } else {
            System.out.println("Assigned teacher not found!");
            return false;
        }

    } catch (SQLException e) {

        if ("23000".equals(e.getSQLState())) {
            System.out.println(
                    "Course could not be added! Duplicate ID or database constraint violation."
            );
        } else {
            System.out.println("Database error while adding course!");
            e.printStackTrace();
        }

        return false;
    }
}

    
public Course searchCourse(String courseID) {

    if (courseID == null || courseID.trim().isEmpty()) {
        System.out.println("Course ID cannot be empty!");
        return null;
    }

    String sql = "SELECT c.course_id, c.course_name, "
            + "t.id AS teacher_db_id, t.teacher_id, "
            + "t.name, t.age, t.email, t.phone, "
            + "t.subject, t.salary "
            + "FROM courses c "
            + "LEFT JOIN teachers t ON c.teacher_id = t.id "
            + "WHERE c.course_id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, courseID.trim());

        try (ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {

                Teacher teacher = null;

                // Check whether a teacher is assigned
                if (resultSet.getObject("teacher_db_id") != null) {

                    teacher = new Teacher(
                            resultSet.getInt("teacher_db_id"),
                            resultSet.getString("name"),
                            resultSet.getInt("age"),
                            resultSet.getString("email"),
                            resultSet.getString("phone"),
                            resultSet.getString("teacher_id"),
                            resultSet.getString("subject"),
                            resultSet.getDouble("salary")
                    );
                }

                Course course = new Course(
                        resultSet.getString("course_id"),
                        resultSet.getString("course_name"),
                        teacher
                );

                System.out.println("Course found successfully!");
                return course;
            }
        }

        System.out.println("Course not found!");
        return null;

    } catch (SQLException e) {

        System.out.println("Database error while searching course!");
        e.printStackTrace();
        return null;
    }
}

public boolean updateCourse(Course course) {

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

    if (course.getAssignedTeacher() == null ||
        course.getAssignedTeacher().getTeacherID() == null ||
        course.getAssignedTeacher().getTeacherID().trim().isEmpty()) {
        System.out.println("Invalid assigned teacher!");
        return false;
    }

    String sql = "UPDATE courses c "
            + "JOIN teachers t ON t.teacher_id = ? "
            + "SET c.course_name = ?, c.teacher_id = t.id "
            + "WHERE c.course_id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1,
                course.getAssignedTeacher().getTeacherID().trim());
        statement.setString(2, course.getCourseName().trim());
        statement.setString(3, course.getCourseID().trim());

        int rowsUpdated = statement.executeUpdate();

        if (rowsUpdated == 1) {
            System.out.println("Course updated successfully!");
            return true;
        } else {
            System.out.println(
                    "Course or assigned teacher not found, or no changes were made!");
            return false;
        }

    } catch (SQLException e) {
        System.out.println("Database error while updating course!");
        e.printStackTrace();
        return false;
    }
}

    
public boolean deleteCourse(String courseID) {

    if (courseID == null || courseID.trim().isEmpty()) {
        System.out.println("Course ID cannot be empty!");
        return false;
    }

    String sql = "DELETE FROM courses WHERE course_id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, courseID.trim());

        int rowsDeleted = statement.executeUpdate();

        if (rowsDeleted == 1) {
            System.out.println("Course deleted successfully!");
            return true;
        } else {
            System.out.println("Course not found!");
            return false;
        }

    } catch (SQLException e) {
        System.out.println("Database error while deleting course!");
        e.printStackTrace();
        return false;
    }
}
}
