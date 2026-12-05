

package com.school.service;

import com.school.model.Attendance;
import com.school.model.AttendanceStatus;
import com.school.model.User;
import com.school.model.Teacher;
import com.school.model.Student;
import com.school.model.Course;
import com.school.DBConnection;
import com.school.exception.InvalidAttendanceException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

public class AttendanceService {
    
    // Database needed
    
public boolean addAttendance(
        User currentUser, Attendance attendance)
        throws InvalidAttendanceException {

    // Authentication check
    if (currentUser == null) {
        System.out.println("Authentication required!");
        return false;
    }

    if (currentUser.getRole() == null) {
        System.out.println("User role is not assigned!");
        return false;
    }

    String role = currentUser.getRole().trim();

    if (!role.equalsIgnoreCase("ADMIN") &&
        !role.equalsIgnoreCase("TEACHER")) {
        System.out.println("Access denied!");
        return false;
    }

    // Attendance validation
    if (attendance == null) {
        throw new InvalidAttendanceException(
                "Invalid attendance information!");
    }

    if (attendance.getAttendanceID() == null ||
        attendance.getAttendanceID().trim().isEmpty()) {
        throw new InvalidAttendanceException(
                "Attendance ID cannot be empty!");
    }

    if (attendance.getAssignedStudent() == null ||
        attendance.getAssignedStudent().getStudentID() == null ||
        attendance.getAssignedStudent().getStudentID().trim().isEmpty()) {
        throw new InvalidAttendanceException(
                "A valid student must be assigned!");
    }

    if (attendance.getAssignedCourse() == null ||
        attendance.getAssignedCourse().getCourseID() == null ||
        attendance.getAssignedCourse().getCourseID().trim().isEmpty()) {
        throw new InvalidAttendanceException(
                "A valid course must be assigned!");
    }

    if (attendance.getStatus() == null) {
        throw new InvalidAttendanceException(
                "Attendance status cannot be empty!");
    }

    if (attendance.getDate() == null) {
        throw new InvalidAttendanceException(
                "Attendance date cannot be empty!");
    }

    String courseID =
            attendance.getAssignedCourse().getCourseID().trim();

    String studentID =
            attendance.getAssignedStudent().getStudentID().trim();

    try (Connection connection = DBConnection.getConnection()) {

        // Verify teacher owns the course using database records
        if (role.equalsIgnoreCase("TEACHER")) {

            if (!(currentUser.getLinkedPerson() instanceof Teacher)) {
                System.out.println("Invalid teacher account!");
                return false;
            }

            Teacher loggedInTeacher =
                    (Teacher) currentUser.getLinkedPerson();

            if (loggedInTeacher.getTeacherID() == null ||
                loggedInTeacher.getTeacherID().trim().isEmpty()) {
                System.out.println("Invalid teacher account!");
                return false;
            }

            String teacherSQL =
                    "SELECT 1 FROM courses c "
                    + "JOIN teachers t ON c.teacher_id = t.id "
                    + "WHERE c.course_id = ? AND t.teacher_id = ?";

            try (PreparedStatement teacherStatement =
                    connection.prepareStatement(teacherSQL)) {

                teacherStatement.setString(1, courseID);
                teacherStatement.setString(
                        2, loggedInTeacher.getTeacherID().trim());

                try (ResultSet teacherResult =
                        teacherStatement.executeQuery()) {

                    if (!teacherResult.next()) {
                        System.out.println(
                                "You can only manage attendance for your assigned courses!");
                        return false;
                    }
                }
            }
        }

        // Insert attendance only if student and course exist
        // and no attendance already exists for that date
        //db insertion
        String sql =
                "INSERT INTO attendance "
                + "(attendance_id, student_id, course_id, status, attendance_date) "
                + "SELECT ?, s.id, c.id, ?, ? "
                + "FROM students s "
                + "JOIN courses c ON c.course_id = ? "
                + "WHERE s.student_id = ? "
                + "AND NOT EXISTS ("
                + "SELECT 1 FROM attendance a "
                + "WHERE a.student_id = s.id "
                + "AND a.course_id = c.id "
                + "AND a.attendance_date = ?)";

        try (PreparedStatement statement =
                connection.prepareStatement(sql)) {

            statement.setString(
                    1, attendance.getAttendanceID().trim());

            statement.setString(
                    2, attendance.getStatus().name());

            statement.setDate(
                    3, Date.valueOf(attendance.getDate()));

            statement.setString(4, courseID);
            statement.setString(5, studentID);

            statement.setDate(
                    6, Date.valueOf(attendance.getDate()));

            int rowsInserted = statement.executeUpdate();

            if (rowsInserted == 1) {
                System.out.println("Attendance added successfully!");
                return true;
            } else {
                System.out.println(
                        "Student or course not found, or duplicate attendance!");
                return false;
            }
        }

    } catch (SQLException e) {

        if ("23000".equals(e.getSQLState())) {
            System.out.println(
                    "Attendance could not be added! Duplicate ID or database constraint violation.");
        } else {
            System.out.println("Database error while adding attendance!");
            e.printStackTrace();
        }

        return false;
    }
}
//SEARCH
   
public Attendance searchAttendance(
        User currentUser, String attendanceID)
        throws InvalidAttendanceException {

    // Authentication check
    if (currentUser == null) {
        System.out.println("Authentication required!");
        return null;
    }

    if (currentUser.getRole() == null) {
        System.out.println("User role is not assigned!");
        return null;
    }

    String role = currentUser.getRole().trim();

    if (!role.equalsIgnoreCase("ADMIN") &&
        !role.equalsIgnoreCase("TEACHER") &&
        !role.equalsIgnoreCase("STUDENT")) {
        System.out.println("Access denied!");
        return null;
    }

    if (attendanceID == null ||
        attendanceID.trim().isEmpty()) {
        throw new InvalidAttendanceException(
                "Attendance ID cannot be empty!");
    }

    String sql =
            "SELECT "
            + "a.attendance_id, a.status, a.attendance_date, "

            + "s.id AS student_db_id, "
            + "s.student_id, s.name AS student_name, "
            + "s.age AS student_age, s.email AS student_email, "
            + "s.phone AS student_phone, "
            + "s.class_name, s.section, "

            + "c.id AS course_db_id, "
            + "c.course_id, c.course_name, "

            + "t.id AS teacher_db_id, "
            + "t.teacher_id, t.name AS teacher_name, "
            + "t.age AS teacher_age, t.email AS teacher_email, "
            + "t.phone AS teacher_phone, "
            + "t.subject, t.salary "

            + "FROM attendance a "
            + "LEFT JOIN students s ON a.student_id = s.id "
            + "LEFT JOIN courses c ON a.course_id = c.id "
            + "LEFT JOIN teachers t ON c.teacher_id = t.id "

            + "WHERE a.attendance_id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement =
                 connection.prepareStatement(sql)) {

        statement.setString(1, attendanceID.trim());

        try (ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {

                // Student ownership check
                if (role.equalsIgnoreCase("STUDENT")) {

                    if (!(currentUser.getLinkedPerson()
                            instanceof Student)) {
                        System.out.println("Invalid student account!");
                        return null;
                    }

                    Student loggedInStudent =
                            (Student) currentUser.getLinkedPerson();

                    String recordStudentID =
                            resultSet.getString("student_id");

                   if (loggedInStudent.getStudentID() == null ||
    loggedInStudent.getStudentID().trim().isEmpty() ||
    recordStudentID == null ||
    !loggedInStudent.getStudentID().trim().equals(
            recordStudentID.trim())) {

    System.out.println("You can only view your own attendance!");
    return null;
}
                }

                // Teacher ownership check
                if (role.equalsIgnoreCase("TEACHER")) {

                    if (!(currentUser.getLinkedPerson()
                            instanceof Teacher)) {
                        System.out.println("Invalid teacher account!");
                        return null;
                    }

                    Teacher loggedInTeacher =
                            (Teacher) currentUser.getLinkedPerson();

                    String recordTeacherID =
                            resultSet.getString("teacher_id");

                   if (loggedInTeacher.getTeacherID() == null ||
    loggedInTeacher.getTeacherID().trim().isEmpty() ||
    recordTeacherID == null ||
    !loggedInTeacher.getTeacherID().trim().equals(
            recordTeacherID.trim())) {

    System.out.println(
            "You can only view attendance for your assigned courses!");
    return null;
}
                }

                // Reconstruct Student
                Student student = null;

                if (resultSet.getObject("student_db_id") != null) {

                    student = new Student(
                            resultSet.getInt("student_db_id"),
                            resultSet.getString("student_name"),
                            resultSet.getInt("student_age"),
                            resultSet.getString("student_email"),
                            resultSet.getString("student_phone"),
                            resultSet.getString("student_id"),
                            resultSet.getString("class_name"),
                            resultSet.getString("section")
                    );
                }

                // Reconstruct Teacher
                Teacher teacher = null;

                if (resultSet.getObject("teacher_db_id") != null) {

                    teacher = new Teacher(
                            resultSet.getInt("teacher_db_id"),
                            resultSet.getString("teacher_name"),
                            resultSet.getInt("teacher_age"),
                            resultSet.getString("teacher_email"),
                            resultSet.getString("teacher_phone"),
                            resultSet.getString("teacher_id"),
                            resultSet.getString("subject"),
                            resultSet.getDouble("salary")
                    );
                }

                // Reconstruct Course
                Course course = null;

                if (resultSet.getObject("course_db_id") != null) {

                    course = new Course(
                            resultSet.getString("course_id"),
                            resultSet.getString("course_name"),
                            teacher
                    );
                }

                Attendance attendance = new Attendance(
                        resultSet.getString("attendance_id"),
                        student,
                        AttendanceStatus.valueOf(
                                resultSet.getString("status")),
                        resultSet.getDate(
                                "attendance_date").toLocalDate(),
                        course
                );

                System.out.println(
                        "Attendance found successfully!");

                return attendance;
            }
        }

        System.out.println("Attendance not found!");
        return null;

    } catch (SQLException e) {

        System.out.println(
                "Database error while searching attendance!");
        e.printStackTrace();
        return null;
    }
}

     
     //updateattendace


public boolean updateAttendance(
        User currentUser, Attendance attendance)
        throws InvalidAttendanceException {

    // Authentication check
    if (currentUser == null) {
        System.out.println("Authentication required!");
        return false;
    }

    // Role check
    if (currentUser.getRole() == null ||
        currentUser.getRole().trim().isEmpty()) {

        System.out.println("User role is not assigned!");
        return false;
    }

    String role = currentUser.getRole().trim();

    // Only ADMIN and TEACHER can update attendance
    if (!role.equalsIgnoreCase("ADMIN") &&
        !role.equalsIgnoreCase("TEACHER")) {

        System.out.println("Access denied!");
        return false;
    }

    // Attendance validation
    if (attendance == null) {
        throw new InvalidAttendanceException(
            "Invalid attendance information!"
        );
    }

    if (attendance.getAttendanceID() == null ||
        attendance.getAttendanceID().trim().isEmpty()) {

        throw new InvalidAttendanceException(
            "Attendance ID cannot be empty!"
        );
    }

    if (attendance.getAssignedStudent() == null ||
        attendance.getAssignedStudent().getStudentID() == null ||
        attendance.getAssignedStudent().getStudentID().trim().isEmpty()) {

        throw new InvalidAttendanceException(
            "A valid student must be assigned!"
        );
    }

    if (attendance.getAssignedCourse() == null ||
        attendance.getAssignedCourse().getCourseID() == null ||
        attendance.getAssignedCourse().getCourseID().trim().isEmpty()) {

        throw new InvalidAttendanceException(
            "A valid course must be assigned!"
        );
    }

    if (attendance.getStatus() == null) {
        throw new InvalidAttendanceException(
            "Attendance status cannot be empty!"
        );
    }

    if (attendance.getDate() == null) {
        throw new InvalidAttendanceException(
            "Attendance date cannot be empty!"
        );
    }

    // Extract and normalize IDs
    String attendanceID =
            attendance.getAttendanceID().trim();

    String studentID =
            attendance.getAssignedStudent().getStudentID().trim();

    String courseID =
            attendance.getAssignedCourse().getCourseID().trim();

    // Teacher information
    String teacherID = null;

    if (role.equalsIgnoreCase("TEACHER")) {

        if (!(currentUser.getLinkedPerson() instanceof Teacher)) {
            System.out.println("Invalid teacher account!");
            return false;
        }

        Teacher loggedInTeacher =
                (Teacher) currentUser.getLinkedPerson();

        if (loggedInTeacher.getTeacherID() == null ||
            loggedInTeacher.getTeacherID().trim().isEmpty()) {

            System.out.println("Invalid teacher ID!");
            return false;
        }

        teacherID = loggedInTeacher.getTeacherID().trim();
    }

    // Database update
    try (Connection connection = DBConnection.getConnection()) {

        // Check whether the attendance record exists
        String checkAttendanceSQL =
                "SELECT 1 FROM attendance WHERE attendance_id = ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(checkAttendanceSQL)) {

            statement.setString(1, attendanceID);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (!resultSet.next()) {
                    System.out.println("Attendance record not found!");
                    return false;
                }
            }
        }

        // Teacher authorization for the EXISTING attendance record
        if (role.equalsIgnoreCase("TEACHER")) {

            String checkOldCourseSQL =
                    "SELECT 1 FROM attendance a " +
                    "JOIN courses c ON a.course_id = c.id " +
                    "JOIN teachers t ON c.teacher_id = t.id " +
                    "WHERE a.attendance_id = ? " +
                    "AND t.teacher_id = ?";

            try (PreparedStatement statement =
                         connection.prepareStatement(checkOldCourseSQL)) {

                statement.setString(1, attendanceID);
                statement.setString(2, teacherID);

                try (ResultSet resultSet = statement.executeQuery()) {

                    if (!resultSet.next()) {
                        System.out.println(
                            "You cannot update attendance belonging to another teacher!"
                        );
                        return false;
                    }
                }
            }

            // Teacher authorization for the NEW course
            String checkNewCourseSQL =
                    "SELECT 1 FROM courses c " +
                    "JOIN teachers t ON c.teacher_id = t.id " +
                    "WHERE c.course_id = ? " +
                    "AND t.teacher_id = ?";

            try (PreparedStatement statement =
                         connection.prepareStatement(checkNewCourseSQL)) {

                statement.setString(1, courseID);
                statement.setString(2, teacherID);

                try (ResultSet resultSet = statement.executeQuery()) {

                    if (!resultSet.next()) {
                        System.out.println(
                            "You can only assign attendance to your own courses!"
                        );
                        return false;
                    }
                }
            }
        }

        // Verify that the new student exists
        String checkStudentSQL =
                "SELECT 1 FROM students WHERE student_id = ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(checkStudentSQL)) {

            statement.setString(1, studentID);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (!resultSet.next()) {
                    System.out.println("Student not found!");
                    return false;
                }
            }
        }

        // Verify that the new course exists
        String checkCourseSQL =
                "SELECT 1 FROM courses WHERE course_id = ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(checkCourseSQL)) {

            statement.setString(1, courseID);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (!resultSet.next()) {
                    System.out.println("Course not found!");
                    return false;
                }
            }
        }

        // Prevent duplicate attendance for the same
        // student, course and date
        String checkDuplicateSQL =
                "SELECT 1 FROM attendance duplicate " +
                "JOIN attendance existing " +
                "ON existing.attendance_id = ? " +
                "WHERE duplicate.student_id = " +
                "(SELECT id FROM students WHERE student_id = ?) " +
                "AND duplicate.course_id = " +
                "(SELECT id FROM courses WHERE course_id = ?) " +
                "AND duplicate.attendance_date = ? " +
                "AND duplicate.id <> existing.id";

        try (PreparedStatement statement =
                     connection.prepareStatement(checkDuplicateSQL)) {

            statement.setString(1, attendanceID);
            statement.setString(2, studentID);
            statement.setString(3, courseID);
            statement.setDate(4, Date.valueOf(attendance.getDate()));

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    System.out.println(
                        "Attendance already exists for this student, course and date!"
                    );
                    return false;
                }
            }
        }

        // Update attendance in the database
        String updateSQL =
                "UPDATE attendance a " +
                "JOIN students s ON s.student_id = ? " +
                "JOIN courses c ON c.course_id = ? " +
                "SET a.student_id = s.id, " +
                "a.course_id = c.id, " +
                "a.status = ?, " +
                "a.attendance_date = ? " +
                "WHERE a.attendance_id = ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(updateSQL)) {

            statement.setString(1, studentID);
            statement.setString(2, courseID);
            statement.setString(3, attendance.getStatus().name());
            statement.setDate(4, Date.valueOf(attendance.getDate()));
            statement.setString(5, attendanceID);

            int rowsUpdated = statement.executeUpdate();

            // MySQL can report 0 when the submitted
            // values are identical to the existing values.
            if (rowsUpdated == 1 || rowsUpdated == 0) {
                System.out.println("Attendance updated successfully!");
                return true;
            }
        }

    } catch (SQLException e) {

        if ("23000".equals(e.getSQLState())) {
            System.out.println(
                "Update failed because of a database constraint!"
            );
        } else {
            System.out.println("Attendance update failed!");
            e.printStackTrace();
        }
    }

    return false;
}


     
public boolean deleteAttendance(
        User currentUser, String attendanceID)
        throws InvalidAttendanceException {

    // Authentication check
    if (currentUser == null) {
        System.out.println("Authentication required!");
        return false;
    }

    // Role check
    if (currentUser.getRole() == null ||
        currentUser.getRole().trim().isEmpty()) {

        System.out.println("User role is not assigned!");
        return false;
    }

    // Only ADMIN can delete attendance
    if (!currentUser.getRole().trim().equalsIgnoreCase("ADMIN")) {
        System.out.println(
            "Only administrators can delete attendance!"
        );
        return false;
    }

    // Attendance ID validation
    if (attendanceID == null || attendanceID.trim().isEmpty()) {
        throw new InvalidAttendanceException(
            "Attendance ID cannot be empty!"
        );
    }

    attendanceID = attendanceID.trim();

    // Database deletion
    String deleteSQL =
            "DELETE FROM attendance WHERE attendance_id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement =
                 connection.prepareStatement(deleteSQL)) {

        statement.setString(1, attendanceID);

        int rowsDeleted = statement.executeUpdate();

        if (rowsDeleted == 1) {
            System.out.println("Attendance deleted successfully!");
            return true;
        } else {
            System.out.println("Attendance record not found!");
            return false;
        }

    } catch (SQLException e) {

        if ("23000".equals(e.getSQLState())) {
            System.out.println(
                "Attendance could not be deleted because of a database constraint!"
            );
        } else {
            System.out.println("Attendance deletion failed!");
            e.printStackTrace();
        }
    }

    return false;
}

      //attendance calc logic
      public double calculateAttendancePercentage(int presentClasses, int totalClasses) {

    if (presentClasses < 0 || totalClasses <= 0 ||
        presentClasses > totalClasses) {
        return -1;
    }

    return ((double) presentClasses / totalClasses) * 100;
}
}
