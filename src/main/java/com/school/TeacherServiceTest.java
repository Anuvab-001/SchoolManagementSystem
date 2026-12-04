package com.school;

import com.school.model.Teacher;
import com.school.service.TeacherService;

public class TeacherServiceTest {

    public static void main(String[] args) {

        TeacherService service = new TeacherService();

        // Test 1: Null teacher
        System.out.println("Test 1: Null Teacher");
        service.addTeacher(null);

        // Test 2: Empty Teacher ID
        System.out.println("\nTest 2: Empty Teacher ID");
        Teacher t1 = new Teacher(
            1, "Rahim", 35, "rahim@gmail.com",
            "01712345678", " ", "Mathematics", 30000
        );
        service.addTeacher(t1);

        // Test 3: Empty name
        System.out.println("\nTest 3: Empty Name");
        Teacher t2 = new Teacher(
            2, " ", 35, "rahim@gmail.com",
            "01712345678", "T002", "Mathematics", 30000
        );
        service.addTeacher(t2);

        // Test 4: Empty email
        System.out.println("\nTest 4: Empty Email");
        Teacher t3 = new Teacher(
            3, "Rahim", 35, " ",
            "01712345678", "T003", "Mathematics", 30000
        );
        service.addTeacher(t3);

        // Test 5: Empty phone
        System.out.println("\nTest 5: Empty Phone");
        Teacher t4 = new Teacher(
            4, "Rahim", 35, "rahim@gmail.com",
            " ", "T004", "Mathematics", 30000
        );
        service.addTeacher(t4);

        // Test 6: Empty subject
        System.out.println("\nTest 6: Empty Subject");
        Teacher t5 = new Teacher(
            5, "Rahim", 35, "rahim@gmail.com",
            "01712345678", "T005", " ", 30000
        );
        service.addTeacher(t5);

        // Test 7: Negative salary
        System.out.println("\nTest 7: Negative Salary");
        Teacher t6 = new Teacher(
            6, "Rahim", 35, "rahim@gmail.com",
            "01712345678", "T006", "Mathematics", -5000
        );
        service.addTeacher(t6);

        // Test 8: Valid teacher
        System.out.println("\nTest 8: Valid Teacher");
        Teacher t7 = new Teacher(
            7, "Rahim", 35, "rahim@gmail.com",
            "01712345678", "T007", "Mathematics", 30000
        );
        service.addTeacher(t7);
// Test 9: NaN salary
System.out.println("\nTest 9: NaN Salary");
Teacher t8 = new Teacher(
    8, "Rahim", 35, "rahim@gmail.com",
    "01712345678", "T008", "Mathematics", Double.NaN
);
service.addTeacher(t8);

// Test 10: Positive Infinity
System.out.println("\nTest 10: Positive Infinity");
Teacher t9 = new Teacher(
    9, "Rahim", 35, "rahim@gmail.com",
    "01712345678", "T009", "Mathematics", Double.POSITIVE_INFINITY
);
service.addTeacher(t9);

// Test 11: Negative Infinity
System.out.println("\nTest 11: Negative Infinity");
Teacher t10 = new Teacher(
    10, "Rahim", 35, "rahim@gmail.com",
    "01712345678", "T010", "Mathematics", Double.NEGATIVE_INFINITY
);
service.addTeacher(t10);
System.out.println("\nTest 12: Update Null Teacher");
service.updateTeacher(null);

System.out.println("\nTest 13: Update Empty Teacher ID");
Teacher t11 = new Teacher(
    11, "Rahim", 35, "rahim@gmail.com",
    "01712345678", " ", "Mathematics", 30000
);
service.updateTeacher(t11);

System.out.println("\nTest 14: Update Negative Salary");
Teacher t12 = new Teacher(
    12, "Rahim", 35, "rahim@gmail.com",
    "01712345678", "T012", "Mathematics", -1000
);
service.updateTeacher(t12);

System.out.println("\nTest 15: Update Valid Teacher");
Teacher t13 = new Teacher(
    13, "Rahim", 35, "rahim@gmail.com",
    "01712345678", "T013", "Mathematics", 30000
);
service.updateTeacher(t13);
// Test 16: Search with null ID
System.out.println("\nTest 16: Search Null ID");
service.searchTeacher(null);

// Test 17: Search with empty ID
System.out.println("\nTest 17: Search Empty ID");
service.searchTeacher(" ");

// Test 18: Delete with null ID
System.out.println("\nTest 18: Delete Null ID");
service.deleteTeacher(null);

// Test 19: Delete with empty ID
System.out.println("\nTest 19: Delete Empty ID");
service.deleteTeacher(" ");

// Test 20: Search with valid ID
System.out.println("\nTest 20: Search Valid ID");
service.searchTeacher("T001");

// Test 21: Delete with valid ID
System.out.println("\nTest 21: Delete Valid ID");
service.deleteTeacher("T001");
    }
}