
package com.school.service;
import com.school.model.Student;
import com.school.exception.InvalidAgeException;
import com.school.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
public class StudentService {
    //database needed
public boolean addStudent(Student student) throws InvalidAgeException {

    if (student == null) {
        System.out.println("Invalid student information!");
        return false;
    }

    if (student.getAge() < 0) {
        throw new InvalidAgeException("Student age cannot be negative!");
    }

    if (student.getStudentID() == null ||
        student.getStudentID().trim().isEmpty()) {
        System.out.println("Student ID cannot be empty!");
        return false;
    }

    if (student.getName() == null ||
        student.getName().trim().isEmpty()) {
        System.out.println("Student name cannot be empty!");
        return false;
    }

    String sql = "INSERT INTO students "
            + "(student_id, name, age, email, phone, class_name, section) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, student.getStudentID().trim());
        statement.setString(2, student.getName().trim());
        statement.setInt(3, student.getAge());
        statement.setString(4, student.getEmail());
        statement.setString(5, student.getPhone());
        statement.setString(6, student.getclassName());
        statement.setString(7, student.getsection());

        int rowsInserted = statement.executeUpdate();

        if (rowsInserted == 1) {
            System.out.println("Student added successfully!");
            return true;
        }

    } catch (SQLException e) {
        System.out.println("Could not add student to database!");
        e.printStackTrace();
    }

    return false;
}
    public Student searchStudent(String studentID) {

    if (studentID == null || studentID.trim().isEmpty()) {
        System.out.println("Student ID cannot be empty!");
        return null;
    }

    String sql = "SELECT * FROM students WHERE student_id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, studentID.trim());

        try (ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {

                Student student = new Student(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getInt("age"),
                        resultSet.getString("email"),
                        resultSet.getString("phone"),
                        resultSet.getString("student_id"),
                        resultSet.getString("class_name"),
                        resultSet.getString("section")
                );

                return student;
            }
        }

    } catch (SQLException e) {
        System.out.println("Could not search student in database!");
        e.printStackTrace();
    }

    System.out.println("Student not found!");
    return null;
}
// Update Student
    public boolean updateStudent(Student student) throws InvalidAgeException {

    if (student == null) {
        System.out.println("Invalid student information!");
        return false;
    }

    if (student.getAge() < 0) {
        throw new InvalidAgeException("Student age cannot be negative!");
    }

    if (student.getStudentID() == null ||
        student.getStudentID().trim().isEmpty()) {
        System.out.println("Student ID cannot be empty!");
        return false;
    }

    if (student.getName() == null ||
        student.getName().trim().isEmpty()) {
        System.out.println("Student name cannot be empty!");
        return false;
    }

    String sql = "UPDATE students SET name = ?, age = ?, email = ?, "
            + "phone = ?, class_name = ?, section = ? "
            + "WHERE student_id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, student.getName().trim());
        statement.setInt(2, student.getAge());
        statement.setString(3, student.getEmail());
        statement.setString(4, student.getPhone());
        statement.setString(5, student.getclassName());
        statement.setString(6, student.getsection());
        statement.setString(7, student.getStudentID().trim());

        int rowsUpdated = statement.executeUpdate();

        if (rowsUpdated == 1) {
            System.out.println("Student updated successfully!");
            return true;
        }

        System.out.println("Student not found!");

    } catch (SQLException e) {
        System.out.println("Could not update student in database!");
        e.printStackTrace();
    }

    return false;
}
//delete st
   public boolean deleteStudent(String studentID) {

    if (studentID == null || studentID.trim().isEmpty()) {
        System.out.println("Student ID cannot be empty!");
        return false;
    }

    String sql = "DELETE FROM students WHERE student_id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, studentID.trim());

        int rowsDeleted = statement.executeUpdate();

        if (rowsDeleted == 1) {
            System.out.println("Student deleted successfully!");
            return true;
        }

        System.out.println("Student not found!");

    } catch (SQLException e) {

        if ("23000".equals(e.getSQLState())) {
            System.out.println(
                    "Cannot delete this student because other records are linked to them!"
            );
        } else {
            System.out.println("Could not delete student from database!");
            e.printStackTrace();
        }
    }

    return false;
}
}
