
package com.school.service;
import com.school.model.Result;
import com.school.model.User;
import com.school.model.Teacher;
import com.school.model.Student;
import com.school.exception.InvalidMarksException;
import com.school.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import com.school.model.Course;
public class ResultService {
    //database
    
public boolean addResult(User currentUser, Result result)
        throws InvalidMarksException {

    // Authentication
    if (currentUser == null) {
        System.out.println("Authentication required!");
        return false;
    }

    // Role validation
    if (currentUser.getRole() == null) {
        System.out.println("User role is not assigned!");
        return false;
    }

    // Authorization
    if (!currentUser.getRole().equalsIgnoreCase("ADMIN") &&
        !currentUser.getRole().equalsIgnoreCase("TEACHER")) {

        System.out.println("You are not authorized to add results!");
        return false;
    }

    // Result validation
    if (result == null) {
        System.out.println("Invalid result information!");
        return false;
    }

    if (result.getResultID() == null ||
        result.getResultID().trim().isEmpty()) {

        System.out.println("Result ID cannot be empty!");
        return false;
    }

    if (result.getAssignedStudent() == null ||
        result.getAssignedCourse() == null) {

        System.out.println("Student and course must be assigned!");
        return false;
    }

    // Student ID validation
    if (result.getAssignedStudent().getStudentID() == null ||
        result.getAssignedStudent().getStudentID().trim().isEmpty()) {

        System.out.println("Invalid assigned student!");
        return false;
    }

    // Course ID validation
    if (result.getAssignedCourse().getCourseID() == null ||
        result.getAssignedCourse().getCourseID().trim().isEmpty()) {

        System.out.println("Invalid assigned course!");
        return false;
    }

    // Teacher authorization
    String teacherID = null;

    if (currentUser.getRole().equalsIgnoreCase("TEACHER")) {

        if (!(currentUser.getLinkedPerson() instanceof Teacher)) {
            System.out.println("Teacher profile not linked!");
            return false;
        }

        Teacher loggedInTeacher =
                (Teacher) currentUser.getLinkedPerson();

        Teacher assignedTeacher =
                result.getAssignedCourse().getAssignedTeacher();

        if (loggedInTeacher.getTeacherID() == null ||
            assignedTeacher == null ||
            assignedTeacher.getTeacherID() == null ||
            !assignedTeacher.getTeacherID().equals(
                    loggedInTeacher.getTeacherID())) {

            System.out.println(
                    "You can only manage results for your assigned courses!");
            return false;
        }

        teacherID = loggedInTeacher.getTeacherID();
    }

    // Marks validation
    if (!Double.isFinite(result.getMarks()) ||
        result.getMarks() < 0 ||
        result.getMarks() > 100) {

        throw new InvalidMarksException(
                "Marks must be between 0 and 100!"
        );
    }

    // Database insertion
    String sql;

    if (teacherID == null) {

        sql = "INSERT INTO results "
                + "(result_id, student_id, course_id, marks) "
                + "SELECT ?, s.id, c.id, ? "
                + "FROM students s "
                + "JOIN courses c ON c.course_id = ? "
                + "WHERE s.student_id = ?";

    } else {

        sql = "INSERT INTO results "
                + "(result_id, student_id, course_id, marks) "
                + "SELECT ?, s.id, c.id, ? "
                + "FROM students s "
                + "JOIN courses c ON c.course_id = ? "
                + "JOIN teachers t ON c.teacher_id = t.id "
                + "WHERE s.student_id = ? "
                + "AND t.teacher_id = ?";
    }

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement =
                 connection.prepareStatement(sql)) {

        statement.setString(1, result.getResultID().trim());
        statement.setDouble(2, result.getMarks());
        statement.setString(3,
                result.getAssignedCourse().getCourseID().trim());
        statement.setString(4,
                result.getAssignedStudent().getStudentID().trim());

        if (teacherID != null) {
            statement.setString(5, teacherID);
        }

        int rowsInserted = statement.executeUpdate();

        if (rowsInserted == 1) {
            System.out.println("Result added successfully!");
            return true;
        }

        System.out.println(
                "Student, course, or assigned teacher not found!"
        );
        return false;

    } catch (SQLException e) {

        if ("23000".equals(e.getSQLState())) {
            System.out.println(
                    "Result could not be added! Duplicate Result ID "
                    + "or database constraint violation."
            );
        } else {
            System.out.println("Database error while adding result!");
            e.printStackTrace();
        }

        return false;
    }
}

    //search
    public Result searchResult(User currentUser, String resultID) {

    // Authentication
    if (currentUser == null) {
        System.out.println("Authentication required!");
        return null;
    }

    // Role validation
    if (currentUser.getRole() == null) {
        System.out.println("User role is not assigned!");
        return null;
    }

    // Authorization
    if (!currentUser.getRole().equalsIgnoreCase("ADMIN") &&
        !currentUser.getRole().equalsIgnoreCase("TEACHER") &&
        !currentUser.getRole().equalsIgnoreCase("STUDENT")) {

        System.out.println("You are not authorized to search results!");
        return null;
    }

    // Student profile validation
    if (currentUser.getRole().equalsIgnoreCase("STUDENT")) {

        if (!(currentUser.getLinkedPerson() instanceof Student)) {
            System.out.println("Student profile not linked!");
            return null;
        }
    }

    // Teacher profile validation
    if (currentUser.getRole().equalsIgnoreCase("TEACHER")) {

        if (!(currentUser.getLinkedPerson() instanceof Teacher)) {
            System.out.println("Teacher profile not linked!");
            return null;
        }
    }

    // Result ID validation
    if (resultID == null || resultID.trim().isEmpty()) {
        System.out.println("Result ID cannot be empty!");
        return null;
    }

    // Database search
    String sql = "SELECT "
            + "r.result_id, r.marks, "
            + "s.id AS student_db_id, s.student_id, "
            + "s.name AS student_name, s.age AS student_age, "
            + "s.email AS student_email, s.phone AS student_phone, "
            + "s.class_name, s.section, "
            + "c.id AS course_db_id, c.course_id, "
            + "c.course_name, "
            + "t.id AS teacher_db_id, t.teacher_id, "
            + "t.name AS teacher_name, t.age AS teacher_age, "
            + "t.email AS teacher_email, t.phone AS teacher_phone, "
            + "t.subject, t.salary "
            + "FROM results r "
            + "LEFT JOIN students s ON r.student_id = s.id "
            + "LEFT JOIN courses c ON r.course_id = c.id "
            + "LEFT JOIN teachers t ON c.teacher_id = t.id "
            + "WHERE r.result_id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement =
                 connection.prepareStatement(sql)) {

        statement.setString(1, resultID.trim());

        try (ResultSet rs = statement.executeQuery()) {

            if (!rs.next()) {
                System.out.println("Result not found!");
                return null;
            }

            // Retrieve student
            Student student = null;

            if (rs.getObject("student_db_id") != null) {

                student = new Student(
                        rs.getInt("student_db_id"),
                        rs.getString("student_name"),
                        rs.getInt("student_age"),
                        rs.getString("student_email"),
                        rs.getString("student_phone"),
                        rs.getString("student_id"),
                        rs.getString("class_name"),
                        rs.getString("section")
                );
            }

            // Retrieve teacher
            Teacher teacher = null;

            if (rs.getObject("teacher_db_id") != null) {

                teacher = new Teacher(
                        rs.getInt("teacher_db_id"),
                        rs.getString("teacher_name"),
                        rs.getInt("teacher_age"),
                        rs.getString("teacher_email"),
                        rs.getString("teacher_phone"),
                        rs.getString("teacher_id"),
                        rs.getString("subject"),
                        rs.getDouble("salary")
                );
            }

            // Retrieve course
            Course course = null;

            if (rs.getObject("course_db_id") != null) {

                course = new Course(
                        rs.getString("course_id"),
                        rs.getString("course_name"),
                        teacher
                );
            }

            // Ownership authorization
            if (currentUser.getRole().equalsIgnoreCase("STUDENT")) {

                Student loggedInStudent =
                        (Student) currentUser.getLinkedPerson();

                if (student == null ||
                    !student.getStudentID().equals(
                            loggedInStudent.getStudentID())) {

                    System.out.println(
                            "You can only view your own results!"
                    );
                    return null;
                }
            }

            if (currentUser.getRole().equalsIgnoreCase("TEACHER")) {

                Teacher loggedInTeacher =
                        (Teacher) currentUser.getLinkedPerson();

                if (teacher == null ||
                    !teacher.getTeacherID().equals(
                            loggedInTeacher.getTeacherID())) {

                    System.out.println(
                            "You can only view results for your assigned courses!"
                    );
                    return null;
                }
            }

            // Create result object
            Result result = new Result(
                    rs.getString("result_id"),
                    student,
                    course,
                    rs.getDouble("marks")
            );

            System.out.println("Result found successfully!");
            return result;
        }

    } catch (SQLException e) {

        System.out.println("Database error while searching result!");
        e.printStackTrace();
        return null;
    }
}
  public boolean updateResult(User currentUser, Result result)
        throws InvalidMarksException {

    // Authentication
    if (currentUser == null) {
        System.out.println("Authentication required!");
        return false;
    }

    // Role validation
    if (currentUser.getRole() == null) {
        System.out.println("User role is not assigned!");
        return false;
    }

    // Authorization
    if (!currentUser.getRole().equalsIgnoreCase("ADMIN") &&
        !currentUser.getRole().equalsIgnoreCase("TEACHER")) {

        System.out.println("You are not authorized to update results!");
        return false;
    }

    // Result validation
    if (result == null) {
        System.out.println("Invalid result information!");
        return false;
    }

    if (result.getResultID() == null ||
        result.getResultID().trim().isEmpty()) {

        System.out.println("Result ID cannot be empty!");
        return false;
    }

    if (result.getAssignedStudent() == null) {
        System.out.println("A student must be assigned!");
        return false;
    }

    if (result.getAssignedCourse() == null) {
        System.out.println("A course must be assigned!");
        return false;
    }

    // Student ID validation
    if (result.getAssignedStudent().getStudentID() == null ||
        result.getAssignedStudent().getStudentID().trim().isEmpty()) {

        System.out.println("Invalid assigned student!");
        return false;
    }

    // Course ID validation
    if (result.getAssignedCourse().getCourseID() == null ||
        result.getAssignedCourse().getCourseID().trim().isEmpty()) {

        System.out.println("Invalid assigned course!");
        return false;
    }

    // Teacher authorization
    String teacherID = null;

    if (currentUser.getRole().equalsIgnoreCase("TEACHER")) {

        if (!(currentUser.getLinkedPerson() instanceof Teacher)) {
            System.out.println("Teacher profile not linked!");
            return false;
        }

        Teacher loggedInTeacher =
                (Teacher) currentUser.getLinkedPerson();

        Teacher assignedTeacher =
                result.getAssignedCourse().getAssignedTeacher();

        if (loggedInTeacher.getTeacherID() == null ||
            assignedTeacher == null ||
            assignedTeacher.getTeacherID() == null ||
            !assignedTeacher.getTeacherID().equals(
                    loggedInTeacher.getTeacherID())) {

            System.out.println(
                    "You can only update results for your assigned courses!");
            return false;
        }

        teacherID = loggedInTeacher.getTeacherID();
    }

    // Marks validation
    if (!Double.isFinite(result.getMarks()) ||
        result.getMarks() < 0 ||
        result.getMarks() > 100) {

        throw new InvalidMarksException(
                "Marks must be between 0 and 100!"
        );
    }

    // Database update
    String sql;

    if (teacherID == null) {

        sql = "UPDATE results r "
                + "JOIN students s ON s.student_id = ? "
                + "JOIN courses c ON c.course_id = ? "
                + "SET r.student_id = s.id, "
                + "r.course_id = c.id, "
                + "r.marks = ? "
                + "WHERE r.result_id = ?";

    
} else {

    sql = "UPDATE results r "
            + "JOIN courses old_c ON r.course_id = old_c.id "
            + "JOIN teachers old_t ON old_c.teacher_id = old_t.id "
            + "JOIN students s ON s.student_id = ? "
            + "JOIN courses new_c ON new_c.course_id = ? "
            + "JOIN teachers new_t ON new_c.teacher_id = new_t.id "
            + "SET r.student_id = s.id, "
            + "r.course_id = new_c.id, "
            + "r.marks = ? "
            + "WHERE r.result_id = ? "
            + "AND old_t.teacher_id = ? "
            + "AND new_t.teacher_id = ?";
}

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement =
                 connection.prepareStatement(sql)) {

        statement.setString(1,
                result.getAssignedStudent().getStudentID().trim());

        statement.setString(2,
                result.getAssignedCourse().getCourseID().trim());

        statement.setDouble(3, result.getMarks());

        statement.setString(4, result.getResultID().trim());

       
         if (teacherID != null) {
    statement.setString(5, teacherID);
    statement.setString(6, teacherID);
     }


        int rowsUpdated = statement.executeUpdate();

        if (rowsUpdated == 1) {
            System.out.println("Result updated successfully!");
            return true;
        }

        System.out.println(
                "Result not found, or student/course/teacher assignment is invalid!"
        );
        return false;

    } catch (SQLException e) {

        if ("23000".equals(e.getSQLState())) {
            System.out.println(
                    "Result update failed due to a database constraint violation!"
            );
        } else {
            System.out.println("Database error while updating result!");
            e.printStackTrace();
        }

        return false;
    }
}
    public boolean deleteResult(User currentUser, String resultID) {

    // Authentication
    if (currentUser == null) {
        System.out.println("Authentication required!");
        return false;
    }

    // Role validation
    if (currentUser.getRole() == null) {
        System.out.println("User role is not assigned!");
        return false;
    }

    // Authorization
    if (!currentUser.getRole().equalsIgnoreCase("ADMIN")) {
        System.out.println("Only admin can delete results!");
        return false;
    }

    // Result ID validation
    if (resultID == null || resultID.trim().isEmpty()) {
        System.out.println("Result ID cannot be empty!");
        return false;
    }

    // Database deletion
    String sql = "DELETE FROM results WHERE result_id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement =
                 connection.prepareStatement(sql)) {

        statement.setString(1, resultID.trim());

        int rowsDeleted = statement.executeUpdate();

        if (rowsDeleted == 1) {
            System.out.println("Result deleted successfully!");
            return true;
        }

        System.out.println("Result not found!");
        return false;

    } catch (SQLException e) {

        System.out.println("Database error while deleting result!");
        e.printStackTrace();
        return false;
    }
}
 public String calculateGrade(double marks)
 {
    if (!Double.isFinite(marks) || marks < 0 || marks > 100) {
    return "Invalid Marks";
}
       else if(marks>=80) {
        return "A+";
    }
    else if(marks>=70) {
        return "A";
    }
    else if(marks>=60) {
        return "A-";
    }
    else if(marks>=50) {
        return "B";
    }
    else if(marks>=40) {
        return "C";
    }
    else if(marks>=33) {
        return "D";
    }
    else {
        return "F";
    }
 }
 public double calculateGradePoint(double marks)
 {
   if (!Double.isFinite(marks) || marks < 0 || marks > 100) {
    return -1;
}
    else if (marks >= 80) {
        return 5.00;
    }
    else if (marks >= 70) {
        return 4.00;
    }
    else if (marks >= 60) {
        return 3.50;
    }
    else if (marks >= 50) {
        return 3.00;
    }
    else if (marks >= 40) {
        return 2.00;
    }
    else if (marks >= 33) {
        return 1.00;
    }
    else {
        return 0.00;
    } 
 }
}
