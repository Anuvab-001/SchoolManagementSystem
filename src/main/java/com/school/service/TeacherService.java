

package com.school.service;

import com.school.model.Teacher;
import com.school.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
public class TeacherService {

    // Database needed

public boolean addTeacher(Teacher teacher) {

    // Null check
    if (teacher == null) {
        System.out.println("Invalid teacher information!");
        return false;
    }

    // Teacher ID validation
    if (teacher.getTeacherID() == null ||
        teacher.getTeacherID().trim().isEmpty()) {
        System.out.println("Teacher ID cannot be empty!");
        return false;
    }

    // Teacher name validation
    if (teacher.getName() == null ||
        teacher.getName().trim().isEmpty()) {
        System.out.println("Teacher name cannot be empty!");
        return false;
    }

    // Age validation
    if (teacher.getAge() < 0) {
        System.out.println("Invalid teacher age!");
        return false;
    }

    // Email validation
    if (teacher.getEmail() == null ||
        teacher.getEmail().trim().isEmpty()) {
        System.out.println("Teacher email cannot be empty!");
        return false;
    }

    // Phone validation
    if (teacher.getPhone() == null ||
        teacher.getPhone().trim().isEmpty()) {
        System.out.println("Teacher phone cannot be empty!");
        return false;
    }

    // Subject validation
    if (teacher.getSubject() == null ||
        teacher.getSubject().trim().isEmpty()) {
        System.out.println("Teacher subject cannot be empty!");
        return false;
    }
    // Salary validation
    if (!Double.isFinite(teacher.getSalary()) ||
        teacher.getSalary() < 0) {
        System.out.println("Invalid teacher salary!");
        return false;
    }

    String sql = "INSERT INTO teachers "
            + "(teacher_id, name, age, email, phone, subject, salary) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, teacher.getTeacherID().trim());
        statement.setString(2, teacher.getName().trim());
        statement.setInt(3, teacher.getAge());
        statement.setString(4, teacher.getEmail().trim());
        statement.setString(5, teacher.getPhone().trim());
        statement.setString(6, teacher.getSubject().trim());
        statement.setDouble(7, teacher.getSalary());

        int rowsInserted = statement.executeUpdate();

        if (rowsInserted == 1) {
            System.out.println("Teacher added successfully!");
            return true;
        }

    } catch (SQLException e) {

        if ("23000".equals(e.getSQLState())) {
            System.out.println(
                    "Teacher could not be added! Duplicate ID or database constraint violation."
            );
        } else {
            System.out.println("Database error while adding teacher!");
            e.printStackTrace();
        }
    }

    return false;
}

//search 
   
public Teacher searchTeacher(String teacherID) {

    if (teacherID == null || teacherID.trim().isEmpty()) {
        System.out.println("Teacher ID cannot be empty!");
        return null;
    }

    String sql = "SELECT * FROM teachers WHERE teacher_id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, teacherID.trim());

        try (ResultSet resultSet = statement.executeQuery()){

            if (resultSet.next()) {

                Teacher teacher = new Teacher(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getInt("age"),
                        resultSet.getString("email"),
                        resultSet.getString("phone"),
                        resultSet.getString("teacher_id"),
                        resultSet.getString("subject"),
                        resultSet.getDouble("salary")
                );

                System.out.println("Teacher found successfully!");
                return teacher;
            }
        }

        System.out.println("Teacher not found!");
        return null;

    } catch (SQLException e) {

        System.out.println("Database error while searching teacher!");
        e.printStackTrace();
        return null;
    }
    
}


public boolean updateTeacher(Teacher teacher) {

    // Null check
    if (teacher == null) {
        System.out.println("Invalid teacher information!");
        return false;
    }

    // Teacher ID validation
    if (teacher.getTeacherID() == null ||
        teacher.getTeacherID().trim().isEmpty()) {
        System.out.println("Teacher ID cannot be empty!");
        return false;
    }

    // Teacher name validation
    if (teacher.getName() == null ||
        teacher.getName().trim().isEmpty()) {
        System.out.println("Teacher name cannot be empty!");
        return false;
    }

    // Email validation
    if (teacher.getEmail() == null ||
        teacher.getEmail().trim().isEmpty()) {
        System.out.println("Teacher email cannot be empty!");
        return false;
    }

    // Phone validation
    if (teacher.getPhone() == null ||
        teacher.getPhone().trim().isEmpty()) {
        System.out.println("Teacher phone cannot be empty!");
        return false;
    }

    // Subject validation
    if (teacher.getSubject() == null ||
        teacher.getSubject().trim().isEmpty()) {
        System.out.println("Teacher subject cannot be empty!");
        return false;
    }

    // Age validation
    if (teacher.getAge() < 0) {
        System.out.println("Invalid teacher age!");
        return false;
    }

    // Salary validation
    if (!Double.isFinite(teacher.getSalary()) ||
        teacher.getSalary() < 0) {
        System.out.println("Invalid teacher salary!");
        return false;
    }

    // SQL update query
    String sql = "UPDATE teachers SET name = ?, age = ?, "
            + "email = ?, phone = ?, subject = ?, salary = ? "
            + "WHERE teacher_id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, teacher.getName().trim());
        statement.setInt(2, teacher.getAge());
        statement.setString(3, teacher.getEmail().trim());
        statement.setString(4, teacher.getPhone().trim());
        statement.setString(5, teacher.getSubject().trim());
        statement.setDouble(6, teacher.getSalary());
        statement.setString(7, teacher.getTeacherID().trim());

        int rowsUpdated = statement.executeUpdate();

        if (rowsUpdated == 1) {
            System.out.println("Teacher updated successfully!");
            return true;
        } else {
            System.out.println("Teacher not found!");
            return false;
        }

    } catch (SQLException e) {

        System.out.println("Database error while updating teacher!");
        e.printStackTrace();
        return false;
    }
}


public boolean deleteTeacher(String teacherID) {

    // Teacher ID validation
    if (teacherID == null || teacherID.trim().isEmpty()) {
        System.out.println("Teacher ID cannot be empty!");
        return false;
    }

    String sql = "DELETE FROM teachers WHERE teacher_id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, teacherID.trim());

        int rowsDeleted = statement.executeUpdate();

        if (rowsDeleted == 1) {
            System.out.println("Teacher deleted successfully!");
            return true;
        } else {
            System.out.println("Teacher not found!");
            return false;
        }

    } catch (SQLException e) {

        if ("23000".equals(e.getSQLState())) {
            System.out.println(
                    "Cannot delete this teacher because a user account is linked to them!"
            );
        } else {
            System.out.println("Database error while deleting teacher!");
            e.printStackTrace();
        }

        return false;
    }
}

}

