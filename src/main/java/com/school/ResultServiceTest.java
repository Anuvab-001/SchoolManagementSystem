
package com.school;

import com.school.model.*;
import com.school.service.ResultService;
import com.school.exception.InvalidMarksException;

public class ResultServiceTest {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String testName, boolean condition) {
        if (condition) {
            System.out.println("[PASS] " + testName);
            passed++;
        } else {
            System.out.println("[FAIL] " + testName);
            failed++;
        }
    }

    public static void main(String[] args) throws Exception {

        ResultService service = new ResultService();

        // Sample students
        Student student1 = new Student(
                2, "Student One", 20, "student1@test.com",
                "01700000001", "STU001", "CSE", "A"
        );

        Student student2 = new Student(
                3, "Student Two", 21, "student2@test.com",
                "01700000002", "STU002", "CSE", "B"
        );

        // Sample teachers
        Teacher teacher1 = new Teacher(
                2, "Course Test Teacher", 35,
                "teacher1@test.com", "01800000001",
                "TCH002", "Java", 40000
        );

        Teacher teacher2 = new Teacher(
                3, "Second Test Teacher", 40,
                "teacher2@test.com", "01800000002",
                "TCH003", "Math", 45000
        );

        // Sample courses
        Course course1 = new Course(
                "CRS001", "Java Programming", teacher1
        );

        Course course2 = new Course(
                "CRS002", "Mathematics", teacher2
        );

        // Users
        User admin = new User(
                "USR_ADMIN", "admin", "test", "ADMIN"
        );

        User teacherUser1 = new User(
                "USR_TCH002", "teacher1", "test", "TEACHER"
        );
        teacherUser1.setLinkedPerson(teacher1);

        User teacherUser2 = new User(
                "USR_TCH003", "teacher2", "test", "TEACHER"
        );
        teacherUser2.setLinkedPerson(teacher2);

        User studentUser1 = new User(
                "USR_STU001", "student1", "test", "STUDENT"
        );
        studentUser1.setLinkedPerson(student1);

        User studentUser2 = new User(
                "USR_STU002", "student2", "test", "STUDENT"
        );
        studentUser2.setLinkedPerson(student2);

        System.out.println("\n========== RESULT SERVICE TESTING ==========\n");

        // Temporary test results
        Result result1 = new Result(
                "RES_TEST_001", student1, course1, 85
        );

        Result result2 = new Result(
                "RES_TEST_002", student2, course2, 75
        );

        Result result3 = new Result(
                "RES_TEST_003", student1, course1, 65
        );

        // =====================================
        // 1. ADMIN ADD TESTS
        // =====================================

        System.out.println("\n--- ADMIN ADD TESTS ---");

        check("Admin adds result for STU001",
                service.addResult(admin, result1));

        check("Admin adds result for STU002",
                service.addResult(admin, result2));

        check("Duplicate result ID rejected",
                !service.addResult(admin, result1));

        Result missingStudent = new Result(
                "RES_TEST_004",
                new Student(0, "Missing", 20, "", "",
                        "STU999", "CSE", "A"),
                course1,
                80
        );

        check("Missing student rejected",
                !service.addResult(admin, missingStudent));

        Result missingCourse = new Result(
                "RES_TEST_005",
                student1,
                new Course("CRS999", "Missing Course", teacher1),
                80
        );

        check("Missing course rejected",
                !service.addResult(admin, missingCourse));

        // =====================================
        // 2. SEARCH TESTS
        // =====================================

        System.out.println("\n--- SEARCH TESTS ---");

        check("Admin searches existing result",
                service.searchResult(admin, "RES_TEST_001") != null);

        check("Unknown result returns null",
                service.searchResult(admin, "RES_UNKNOWN") == null);

        check("Student searches own result",
                service.searchResult(studentUser1, "RES_TEST_001") != null);

        check("Student cannot search another student's result",
                service.searchResult(studentUser1, "RES_TEST_002") == null);

        check("Teacher searches assigned course result",
                service.searchResult(teacherUser1, "RES_TEST_001") != null);

        check("Teacher cannot search another teacher's result",
                service.searchResult(teacherUser1, "RES_TEST_002") == null);

        check("Second teacher searches own course result",
                service.searchResult(teacherUser2, "RES_TEST_002") != null);

        // =====================================
        // 3. TEACHER ADD TESTS
        // =====================================

        System.out.println("\n--- TEACHER ADD TESTS ---");

        check("Teacher adds result to assigned course",
                service.addResult(teacherUser1, result3));

        Result unauthorizedResult = new Result(
                "RES_TEST_006", student1, course2, 80
        );

        check("Teacher cannot add result to another teacher's course",
                !service.addResult(teacherUser1, unauthorizedResult));

        // =====================================
        // 4. UPDATE TESTS
        // =====================================

        System.out.println("\n--- UPDATE TESTS ---");

        Result updatedResult3 = new Result(
                "RES_TEST_003", student1, course1, 90
        );

        check("Teacher updates result in assigned course",
                service.updateResult(teacherUser1, updatedResult3));

        Result unauthorizedUpdate = new Result(
                "RES_TEST_002", student2, course2, 90
        );

        check("Teacher cannot update another teacher's result",
                !service.updateResult(teacherUser1, unauthorizedUpdate));

        Result studentUpdate = new Result(
                "RES_TEST_001", student1, course1, 95
        );

        check("Student cannot update result",
                !service.updateResult(studentUser1, studentUpdate));

        Result adminUpdate = new Result(
                "RES_TEST_001", student1, course1, 95
        );

        check("Admin updates result",
                service.updateResult(admin, adminUpdate));

        // =====================================
        // 5. INVALID MARKS TESTS
        // =====================================

        System.out.println("\n--- INVALID MARKS TESTS ---");

        try {
            Result invalidResult = new Result(
                    "RES_TEST_INVALID", student1, course1, 110
            );

            service.addResult(admin, invalidResult);

            check("Marks above 100 rejected", false);

        } catch (InvalidMarksException e) {
            check("Marks above 100 rejected", true);
        }

        try {
            Result invalidResult = new Result(
                    "RES_TEST_INVALID2", student1, course1, -5
            );

            service.addResult(admin, invalidResult);

            check("Negative marks rejected", false);

        } catch (InvalidMarksException e) {
            check("Negative marks rejected", true);
        }

        try {
            Result invalidResult = new Result(
                    "RES_TEST_INVALID3", student1, course1,
                    Double.NaN
            );

            service.addResult(admin, invalidResult);

            check("NaN marks rejected", false);

        } catch (InvalidMarksException e) {
            check("NaN marks rejected", true);
        }

        // =====================================
        // 6. DELETE AUTHORIZATION TESTS
        // =====================================

        System.out.println("\n--- DELETE TESTS ---");

        check("Student cannot delete result",
                !service.deleteResult(studentUser1, "RES_TEST_001"));

        check("Teacher cannot delete result",
                !service.deleteResult(teacherUser1, "RES_TEST_001"));

        check("Admin deletes result",
                service.deleteResult(admin, "RES_TEST_001"));

        check("Deleted result cannot be searched",
                service.searchResult(admin, "RES_TEST_001") == null);

        // =====================================
        // 7. GRADE CALCULATION TESTS
        // =====================================

        System.out.println("\n--- GRADE TESTS ---");

        check("100 marks gives A+",
                service.calculateGrade(100).equals("A+"));

        check("80 marks gives A+",
                service.calculateGrade(80).equals("A+"));

        check("70 marks gives A",
                service.calculateGrade(70).equals("A"));

        check("60 marks gives A-",
                service.calculateGrade(60).equals("A-"));

        check("50 marks gives B",
                service.calculateGrade(50).equals("B"));

        check("40 marks gives C",
                service.calculateGrade(40).equals("C"));

        check("33 marks gives D",
                service.calculateGrade(33).equals("D"));

        check("32 marks gives F",
                service.calculateGrade(32).equals("F"));

        check("Invalid marks give Invalid Marks",
                service.calculateGrade(101).equals("Invalid Marks"));

        check("A+ grade point is 5.00",
                service.calculateGradePoint(80) == 5.00);

        check("F grade point is 0.00",
                service.calculateGradePoint(20) == 0.00);

        // =====================================
        // 8. CLEANUP TEMPORARY RECORDS
        // =====================================

        System.out.println("\n--- CLEANUP ---");

        check("Cleanup RES_TEST_002",
                service.deleteResult(admin, "RES_TEST_002"));

        check("Cleanup RES_TEST_003",
                service.deleteResult(admin, "RES_TEST_003"));

        // =====================================
        // FINAL SUMMARY
        // =====================================

        System.out.println("\n========== TEST SUMMARY ==========");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total:  " + (passed + failed));

        if (failed == 0) {
            System.out.println("\nALL TESTS PASSED!");
        } else {
            System.out.println("\nSOME TESTS FAILED. CHECK ABOVE.");
        }
    }
}
