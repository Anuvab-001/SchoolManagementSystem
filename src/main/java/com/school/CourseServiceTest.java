
package com.school;

import com.school.model.Course;
import com.school.model.Teacher;
import com.school.service.CourseService;
import com.school.service.TeacherService;

public class CourseServiceTest {

    public static void main(String[] args) {

        CourseService service = new CourseService();
        TeacherService teacherService = new TeacherService();

        // Retrieve existing teachers
        Teacher teacher1 = teacherService.searchTeacher("TCH002");
        Teacher teacher2 = teacherService.searchTeacher("TCH003");

        if (teacher1 == null || teacher2 == null) {
            System.out.println("Required teachers not found!");
            return;
        }

        // Add first course
        Course course1 = new Course(
                "CRS001",
                "Java Programming",
                teacher1
        );

        // Add second course
        Course course2 = new Course(
                "CRS002",
                "Mathematics",
                teacher2
        );

        System.out.println("\nAdding courses...");

        boolean added1 = service.addCourse(course1);
        boolean added2 = service.addCourse(course2);

        System.out.println("CRS001: " + added1);
        System.out.println("CRS002: " + added2);

        if (!added1 || !added2) {
            System.out.println("Course creation test failed!");
            return;
        }

        // Verify both courses
        System.out.println("\nVerifying courses...");

        Course found1 = service.searchCourse("CRS001");
        Course found2 = service.searchCourse("CRS002");

        if (found1 != null && found2 != null) {
            System.out.println("Both courses verified!");

            found1.displayCourseDetails();
            found2.displayCourseDetails();
        } else {
            System.out.println("Course verification failed!");
            return;
        }

        // Update first course
        System.out.println("\nTesting course update...");

        Course updatedCourse = new Course(
                "CRS001",
                "Advanced Java Programming",
                teacher1
        );

        boolean updated = service.updateCourse(updatedCourse);

        if (updated) {
            System.out.println("Update test passed!");

            Course searched = service.searchCourse("CRS001");

            if (searched != null) {
                searched.displayCourseDetails();
            }
        } else {
            System.out.println("Update test failed!");
            return;
        }

        // Delete both test courses
        System.out.println("\nDeleting test courses...");

        boolean deleted1 = service.deleteCourse("CRS001");
        boolean deleted2 = service.deleteCourse("CRS002");

        System.out.println("CRS001 deleted: " + deleted1);
        System.out.println("CRS002 deleted: " + deleted2);

        // Verify deletion
        if (service.searchCourse("CRS001") == null &&
            service.searchCourse("CRS002") == null) {

            System.out.println("Verification passed!");
            System.out.println("Both course records deleted.");

        } else {
            System.out.println("Verification failed!");
        }
    }
}
