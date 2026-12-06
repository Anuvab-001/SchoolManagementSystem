
package com.school;

import com.school.model.*;
import com.school.service.*;
import com.school.exception.InvalidAttendanceException;
import java.time.LocalDate;

public class AttendanceServiceTest {

    public static void main(String[] args)
            throws InvalidAttendanceException {

        StudentService studentService = new StudentService();
        TeacherService teacherService = new TeacherService();
        CourseService courseService = new CourseService();
        AttendanceService attendanceService = new AttendanceService();

        // Retrieve existing students and teachers
        Student student1 = studentService.searchStudent("STU001");
        Student student2 = studentService.searchStudent("STU002");

        Teacher teacher1 = teacherService.searchTeacher("TCH002");
        Teacher teacher2 = teacherService.searchTeacher("TCH003");

        if (student1 == null || student2 == null ||
            teacher1 == null || teacher2 == null) {

            System.out.println("Required test records are missing!");
            return;
        }

        // Create test courses
        Course course1 = new Course(
                "CRS001", "Java Programming", teacher1
        );

        Course course2 = new Course(
                "CRS002", "Mathematics", teacher2
        );

        if (courseService.searchCourse("CRS001") == null) {
            courseService.addCourse(course1);
        }

        if (courseService.searchCourse("CRS002") == null) {
            courseService.addCourse(course2);
        }

        course1 = courseService.searchCourse("CRS001");
        course2 = courseService.searchCourse("CRS002");

        if (course1 == null || course2 == null) {
            System.out.println("Course setup failed!");
            return;
        }

        // Create an ADMIN user
        User admin = new User(
                "USR001", "admin", "test-hash", "ADMIN"
        );

        // Create a TEACHER user linked to TCH003
        User teacherUser = new User(
                "USR002", "teacher", "test-hash", "TEACHER"
        );

        teacherUser.setLinkedPerson(teacher2);

        LocalDate today = LocalDate.now();

        // Admin adds attendance for STU001
        Attendance attendance1 = new Attendance(
                "ATT001",
                student1,
                AttendanceStatus.PRESENT,
                today,
                course1
        );

        // Teacher adds attendance for STU002 in their own course
        Attendance attendance2 = new Attendance(
                "ATT002",
                student2,
                AttendanceStatus.ABSENT,
                today,
                course2
        );

        System.out.println("\nTesting attendance insertion...");

        boolean added1 =
                attendanceService.addAttendance(admin, attendance1);

        boolean added2 =
                attendanceService.addAttendance(teacherUser, attendance2);

        System.out.println("ATT001: " + added1);
        System.out.println("ATT002: " + added2);

        // Search both records as admin
        System.out.println("\nVerifying attendance records...");

        Attendance found1 =
                attendanceService.searchAttendance(admin, "ATT001");

        Attendance found2 =
                attendanceService.searchAttendance(admin, "ATT002");

        System.out.println("ATT001 found: " + (found1 != null));
        System.out.println("ATT002 found: " + (found2 != null));
        
        // Create a STUDENT user linked to STU001
        User studentUser = new User(
                "USR003", "student", "test-hash", "STUDENT"
        );

        studentUser.setLinkedPerson(student1);

        System.out.println("\nTesting access permissions...");

        // Teacher TCH003 tries to view TCH002's attendance
        Attendance teacherUnauthorized =
                attendanceService.searchAttendance(
                        teacherUser, "ATT001"
                );

        System.out.println(
                "Teacher blocked from another course: "
                + (teacherUnauthorized == null)
        );

        // Teacher views their own course attendance
        Attendance teacherAuthorized =
                attendanceService.searchAttendance(
                        teacherUser, "ATT002"
                );

        System.out.println(
                "Teacher can view own course: "
                + (teacherAuthorized != null)
        );

        // Student STU001 views their own attendance
        Attendance studentAuthorized =
                attendanceService.searchAttendance(
                        studentUser, "ATT001"
                );

        System.out.println(
                "Student can view own attendance: "
                + (studentAuthorized != null)
        );

        // Student STU001 tries to view STU002's attendance
        Attendance studentUnauthorized =
                attendanceService.searchAttendance(
                        studentUser, "ATT002"
                );

        System.out.println(
                "Student blocked from another student's attendance: "
                + (studentUnauthorized == null)
        );

        // Student tries to add attendance
        boolean studentAdd =
                attendanceService.addAttendance(
                        studentUser,
                        new Attendance(
                                "ATT003",
                                student1,
                                AttendanceStatus.PRESENT,
                                today,
                                course1
                        )
                );

        System.out.println(
                "Student blocked from adding attendance: "
                + (!studentAdd)
        );

        // Teacher tries to delete attendance
        boolean teacherDelete =
                attendanceService.deleteAttendance(
                        teacherUser, "ATT002"
                );

        System.out.println(
                "Teacher blocked from deleting attendance: "
                + (!teacherDelete)
        );

        System.out.println("\nTesting attendance update...");

        Attendance updatedAttendance = new Attendance(
                "ATT001",
                student1,
                AttendanceStatus.LATE,
                today,
                course1
        );

        boolean updated = attendanceService.updateAttendance(
                admin, updatedAttendance
        );

        System.out.println("Update result: " + updated);

        Attendance updatedRecord =
                attendanceService.searchAttendance(admin, "ATT001");

        if (updatedRecord != null) {
            System.out.println(
                    "Updated status: " + updatedRecord.getStatus()
            );
        }

        System.out.println("\nTesting attendance deletion...");

        boolean deleted = attendanceService.deleteAttendance(
                admin, "ATT002"
        );

        System.out.println("Delete result: " + deleted);

        Attendance deletedRecord =
                attendanceService.searchAttendance(admin, "ATT002");

        System.out.println(
                "Deletion verified: " + (deletedRecord == null)
        );

    }
}
