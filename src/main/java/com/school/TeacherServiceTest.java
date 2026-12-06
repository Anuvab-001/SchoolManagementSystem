
package com.school;

import com.school.model.Teacher;
import com.school.service.TeacherService;

public class TeacherServiceTest {

    public static void main(String[] args) {

        TeacherService service = new TeacherService();

        // Delete existing test teacher
        boolean deleted = service.deleteTeacher("TCH001");

        if (deleted) {

            System.out.println("\nDelete test passed!");

            // Verify that the teacher no longer exists
            if (service.searchTeacher("TCH001") == null) {
                System.out.println("Verification passed!");
                System.out.println("Teacher record no longer exists.");
            } else {
                System.out.println("Verification failed!");
            }

        } else {
            System.out.println("TCH001 deletion skipped or failed.");
        }

        // Add second test teacher
        System.out.println("\nAdding second test teacher...");

        Teacher teacher = new Teacher(
                0,
                "Second Test Teacher",
                38,
                "teacher3@test.com",
                "01733333333",
                "TCH003",
                "Mathematics",
                50000.00
        );

        boolean added = service.addTeacher(teacher);

        if (added) {
            System.out.println("TCH003 added successfully!");
        } else {
            System.out.println("TCH003 could not be added.");
        }
    }
}
