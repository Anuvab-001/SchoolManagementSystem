
package com.school.service;

import com.school.DBConnection;
import com.school.model.User;
import com.school.model.Student;
import com.school.model.Teacher;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.mindrot.jbcrypt.BCrypt;

public class AuthService {

    // Login using username and password
    public User login(String username, String password) {

        if (username == null || username.trim().isEmpty()) {
            System.out.println("Username cannot be empty!");
            return null;
        }

        if (password == null || password.isEmpty()) {
            System.out.println("Password cannot be empty!");
            return null;
        }

        String sql = "SELECT * FROM users WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username.trim());

            String userID;
            String dbUsername;
            String passwordHash;
            String role;
            int linkedID;
            boolean hasLinkedID;

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next()) {
                    System.out.println("Invalid username or password!");
                    return null;
                }

                userID = rs.getString("user_id");
                dbUsername = rs.getString("username");
                passwordHash = rs.getString("password_hash");
                role = rs.getString("role");

                if (role.equalsIgnoreCase("STUDENT")) {
                    linkedID = rs.getInt("student_id");
                    hasLinkedID = !rs.wasNull();
                } 
                else if (role.equalsIgnoreCase("TEACHER")) {
                    linkedID = rs.getInt("teacher_id");
                    hasLinkedID = !rs.wasNull();
                } 
                else {
                    linkedID = 0;
                    hasLinkedID = false;
                }
            }

            // Verify password using BCrypt
            try {
                if (passwordHash == null ||
                    !BCrypt.checkpw(password, passwordHash)) {

                    System.out.println("Invalid username or password!");
                    return null;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid password hash!");
                return null;
            }

            User user = new User(
                    userID, dbUsername, passwordHash, role
            );

            // Load linked student information
            if (role.equalsIgnoreCase("STUDENT")) {

                if (!hasLinkedID) {
                    return null;
                }

                Student student = loadStudent(con, linkedID);

                if (student == null) {
                    return null;
                }

                user.setLinkedPerson(student);
            }

            // Load linked teacher information
            else if (role.equalsIgnoreCase("TEACHER")) {

                if (!hasLinkedID) {
                    return null;
                }

                Teacher teacher = loadTeacher(con, linkedID);

                if (teacher == null) {
                    return null;
                }

                user.setLinkedPerson(teacher);
            }

            else if (!role.equalsIgnoreCase("ADMIN")) {
                return null;
            }

            System.out.println("Login successful!");
            return user;

        } catch (SQLException e) {
            System.out.println("Login error: " + e.getMessage());
            return null;
        }
    }

    // Load student information
    private Student loadStudent(Connection con, int id)
            throws SQLException {

        String sql = "SELECT * FROM students WHERE id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("age"),
                            rs.getString("email"),
                            rs.getString("phone"),
                            rs.getString("student_id"),
                            rs.getString("class_name"),
                            rs.getString("section")
                    );
                }
            }
        }

        return null;
    }

    // Load teacher information
    private Teacher loadTeacher(Connection con, int id)
            throws SQLException {

        String sql = "SELECT * FROM teachers WHERE id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Teacher(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("age"),
                            rs.getString("email"),
                            rs.getString("phone"),
                            rs.getString("teacher_id"),
                            rs.getString("subject"),
                            rs.getDouble("salary")
                    );
                }
            }
        }

        return null;
    }

    // Logout
    public void logout() {
        System.out.println("User logged out successfully!");
    }

    // Check user role
    public boolean hasRole(User user, String requiredRole) {

        if (user == null || user.getRole() == null ||
            requiredRole == null || requiredRole.trim().isEmpty()) {

            return false;
        }

        return user.getRole().equalsIgnoreCase(requiredRole);
    }
}

