
package com.school;

import com.school.model.*;
import com.school.service.ResultService;
import com.school.service.FeeService;
import com.school.service.AttendanceService;
import com.school.exception.InvalidMarksException;
import com.school.exception.InvalidFeeException;
import com.school.exception.InvalidAttendanceException;
import java.time.LocalDate;

public class SchoolManagementSystem {

    public static void main(String[] args) {

        System.out.println("School Management System Started!");

        // Create ADMIN
        User admin = new User(
            "U001", "admin", "12345", "ADMIN"
        );

        // Create Student
        Student student = new Student(
            1, "Rahim", 20, "rahim@gmail.com",
            "01700000000", "S001", "CSE", "A"
        );

        // Create Course
        Course course = new Course(
            "C001", "Java OOP", null
        );

        // Create Services
        ResultService resultService = new ResultService();
        FeeService feeService = new FeeService();
        AttendanceService attendanceService = new AttendanceService();

        // =================================
        // ADD RESULT - INVALID MARKS TEST
        // =================================

        System.out.println("\n===== ADD INVALID MARKS TEST =====");

        Result invalidResult = new Result(
            "R001", student, course, 105
        );

        try {
            boolean status = resultService.addResult(admin, invalidResult);
            System.out.println("Result: " + status);
        }
        catch (InvalidMarksException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // =================================
        // ADD RESULT - VALID MARKS TEST
        // =================================

        System.out.println("\n===== ADD VALID MARKS TEST =====");

        Result validResult = new Result(
            "R002", student, course, 85
        );

        try {
            boolean status = resultService.addResult(admin, validResult);
            System.out.println("Result: " + status);
        }
        catch (InvalidMarksException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // =================================
        // UPDATE RESULT - INVALID MARKS TEST
        // =================================

        System.out.println("\n===== UPDATE INVALID MARKS TEST =====");

        Result invalidUpdate = new Result(
            "R003", student, course, -10
        );

        try {
            boolean status = resultService.updateResult(admin, invalidUpdate);
            System.out.println("Result: " + status);
        }
        catch (InvalidMarksException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // =================================
        // UPDATE RESULT - VALID MARKS TEST
        // =================================

        System.out.println("\n===== UPDATE VALID MARKS TEST =====");

        Result validUpdate = new Result(
            "R004", student, course, 90
        );

        try {
            boolean status = resultService.updateResult(admin, validUpdate);
            System.out.println("Result: " + status);
        }
        catch (InvalidMarksException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // =================================
        // ADD RESULT - NAN TEST
        // =================================

        System.out.println("\n===== ADD NAN MARKS TEST =====");

        Result nanResult = new Result(
            "R005", student, course, Double.NaN
        );

        try {
            boolean status = resultService.addResult(admin, nanResult);
            System.out.println("Result: " + status);
        }
        catch (InvalidMarksException e) {
            System.out.println("NaN TEST -> Exception caught: " + e.getMessage());
        }

        // =================================
        // ADD RESULT - POSITIVE INFINITY
        // =================================

        System.out.println("\n===== ADD POSITIVE INFINITY TEST =====");

        Result positiveInfinityResult = new Result(
            "R006", student, course, Double.POSITIVE_INFINITY
        );

        try {
            boolean status = resultService.addResult(admin, positiveInfinityResult);
            System.out.println("Result: " + status);
        }
        catch (InvalidMarksException e) {
            System.out.println("POSITIVE INFINITY TEST -> Exception caught: " + e.getMessage());
        }

        // =================================
        // ADD RESULT - NEGATIVE INFINITY
        // =================================

        System.out.println("\n===== ADD NEGATIVE INFINITY TEST =====");

        Result negativeInfinityResult = new Result(
            "R007", student, course, Double.NEGATIVE_INFINITY
        );

        try {
            boolean status = resultService.addResult(admin, negativeInfinityResult);
            System.out.println("Result: " + status);
        }
        catch (InvalidMarksException e) {
            System.out.println("NEGATIVE INFINITY TEST -> Exception caught: " + e.getMessage());
        }

        // =================================
        // UPDATE RESULT - NAN TEST
        // =================================

        System.out.println("\n===== UPDATE NAN MARKS TEST =====");

        Result nanUpdate = new Result(
            "R008", student, course, Double.NaN
        );

        try {
            boolean status = resultService.updateResult(admin, nanUpdate);
            System.out.println("Result: " + status);
        }
        catch (InvalidMarksException e) {
            System.out.println("UPDATE NAN TEST -> Exception caught: " + e.getMessage());
        }

        // =================================
        // UPDATE RESULT - POSITIVE INFINITY
        // =================================

        System.out.println("\n===== UPDATE POSITIVE INFINITY TEST =====");

        Result positiveInfinityUpdate = new Result(
            "R009", student, course, Double.POSITIVE_INFINITY
        );

        try {
            boolean status = resultService.updateResult(admin, positiveInfinityUpdate);
            System.out.println("Result: " + status);
        }
        catch (InvalidMarksException e) {
            System.out.println("UPDATE POSITIVE INFINITY TEST -> Exception caught: " + e.getMessage());
        }

        // =================================
        // UPDATE RESULT - NEGATIVE INFINITY
        // =================================

        System.out.println("\n===== UPDATE NEGATIVE INFINITY TEST =====");

        Result negativeInfinityUpdate = new Result(
            "R010", student, course, Double.NEGATIVE_INFINITY
        );

        try {
            boolean status = resultService.updateResult(admin, negativeInfinityUpdate);
            System.out.println("Result: " + status);
        }
        catch (InvalidMarksException e) {
            System.out.println("UPDATE NEGATIVE INFINITY TEST -> Exception caught: " + e.getMessage());
        }

        // =================================
        // GRADE CALCULATION TEST
        // =================================

        System.out.println("\n===== GRADE CALCULATION TEST =====");

        System.out.println("Marks: 85");
        System.out.println("Grade: " +
            resultService.calculateGrade(85));

        System.out.println("Grade Point: " +
            resultService.calculateGradePoint(85));

        // =================================
        // GRADE CALCULATION - NAN TEST
        // =================================

        System.out.println("\n===== GRADE NAN TEST =====");

        System.out.println("NaN Grade: " +
            resultService.calculateGrade(Double.NaN));

        System.out.println("NaN Grade Point: " +
            resultService.calculateGradePoint(Double.NaN));

        // =================================
        // GRADE CALCULATION - INFINITY TEST
        // =================================

        System.out.println("\n===== GRADE INFINITY TEST =====");

        System.out.println("Infinity Grade: " +
            resultService.calculateGrade(Double.POSITIVE_INFINITY));

        System.out.println("Infinity Grade Point: " +
            resultService.calculateGradePoint(Double.POSITIVE_INFINITY));

        // =================================
        // FEE SERVICE TESTS
        // =================================

        System.out.println("\n===== FEE SERVICE TESTS =====");

        // VALID FEE TEST
        System.out.println("\n===== VALID FEE TEST =====");

        Fee validFee = new Fee(
            "F001", student, 10000, 5000
        );

        try {
            boolean status = feeService.addFee(validFee);
            System.out.println("Result: " + status);
        }
        catch (InvalidFeeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // NEGATIVE TOTAL AMOUNT TEST
        System.out.println("\n===== NEGATIVE TOTAL TEST =====");

        Fee negativeTotal = new Fee(
            "F002", student, -1000, 500
        );

        try {
            boolean status = feeService.addFee(negativeTotal);
            System.out.println("Result: " + status);
        }
        catch (InvalidFeeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // NEGATIVE PAID AMOUNT TEST
        System.out.println("\n===== NEGATIVE PAID TEST =====");

        Fee negativePaid = new Fee(
            "F003", student, 10000, -500
        );

        try {
            boolean status = feeService.addFee(negativePaid);
            System.out.println("Result: " + status);
        }
        catch (InvalidFeeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // PAID AMOUNT EXCEEDS TOTAL TEST
        System.out.println("\n===== EXCESS PAID AMOUNT TEST =====");

        Fee excessPaid = new Fee(
            "F004", student, 5000, 7000
        );

        try {
            boolean status = feeService.addFee(excessPaid);
            System.out.println("Result: " + status);
        }
        catch (InvalidFeeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // NAN AMOUNT TEST
        System.out.println("\n===== NAN AMOUNT TEST =====");

        Fee nanFee = new Fee(
            "F005", student, Double.NaN, 500
        );

        try {
            boolean status = feeService.addFee(nanFee);
            System.out.println("Result: " + status);
        }
        catch (InvalidFeeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        System.out.println("\nProgram continues!");

        // =================================
        // UPDATE FEE TESTS
        // =================================

        System.out.println("\n===== UPDATE FEE TESTS =====");

        // VALID UPDATE TEST
        System.out.println("\n===== VALID FEE UPDATE TEST =====");

        Fee validFeeUpdate = new Fee(
            "F006", student, 10000, 6000
        );

        try {
            boolean status = feeService.updateFee(validFeeUpdate);
            System.out.println("Result: " + status);
        }
        catch (InvalidFeeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // NEGATIVE TOTAL TEST
        System.out.println("\n===== UPDATE NEGATIVE TOTAL TEST =====");

        Fee negativeTotalUpdate = new Fee(
            "F007", student, -1000, 500
        );

        try {
            boolean status = feeService.updateFee(negativeTotalUpdate);
            System.out.println("Result: " + status);
        }
        catch (InvalidFeeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // NEGATIVE PAID TEST
        System.out.println("\n===== UPDATE NEGATIVE PAID TEST =====");

        Fee negativePaidUpdate = new Fee(
            "F008", student, 10000, -500
        );

        try {
            boolean status = feeService.updateFee(negativePaidUpdate);
            System.out.println("Result: " + status);
        }
        catch (InvalidFeeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // EXCESS PAID TEST
        System.out.println("\n===== UPDATE EXCESS PAID TEST =====");

        Fee excessPaidUpdate = new Fee(
            "F009", student, 5000, 7000
        );

        try {
            boolean status = feeService.updateFee(excessPaidUpdate);
            System.out.println("Result: " + status);
        }
        catch (InvalidFeeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // INFINITE AMOUNT TEST
        System.out.println("\n===== UPDATE INFINITE AMOUNT TEST =====");

        Fee infiniteFeeUpdate = new Fee(
            "F010", student, Double.POSITIVE_INFINITY, 500
        );

        try {
            boolean status = feeService.updateFee(infiniteFeeUpdate);
            System.out.println("Result: " + status);
        }
        catch (InvalidFeeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // =================================
        // ATTENDANCE SERVICE TESTS
        // =================================

        System.out.println("\n===== ATTENDANCE SERVICE TESTS =====");

        // INVALID ATTENDANCE TEST
        System.out.println("\n===== INVALID ATTENDANCE TEST =====");

        try {
            boolean status = attendanceService.addAttendance(admin, null);
            System.out.println("Result: " + status);
        }
        catch (InvalidAttendanceException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // EMPTY ATTENDANCE ID TEST
        System.out.println("\n===== EMPTY ATTENDANCE ID TEST =====");

        Attendance invalidAttendance = new Attendance(
            " ", student, AttendanceStatus.PRESENT,
            LocalDate.now(), course
        );

        try {
            boolean status = attendanceService.addAttendance(admin, invalidAttendance);
            System.out.println("Result: " + status);
        }
        catch (InvalidAttendanceException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        System.out.println("\n===== ALL TESTS COMPLETED =====");
    }
}

