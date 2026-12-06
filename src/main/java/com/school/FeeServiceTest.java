
package com.school;

import com.school.model.Fee;
import com.school.model.Student;
import com.school.service.FeeService;
import com.school.exception.InvalidFeeException;

public class FeeServiceTest {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            System.out.println("[PASS] " + name);
            passed++;
        } else {
            System.out.println("[FAIL] " + name);
            failed++;
        }
    }

    public static void main(String[] args) throws Exception {

        FeeService service = new FeeService();

        Student student1 = new Student(
                2, "Student One", 20, "student1@test.com",
                "01700000001", "STU001", "CSE", "A"
        );

        Student student2 = new Student(
                3, "Student Two", 21, "student2@test.com",
                "01700000002", "STU002", "CSE", "B"
        );

        System.out.println("\n========== FEE SERVICE TESTING ==========");

        Fee fee1 = new Fee("FEE_TEST_001", student1, 10000, 4000);
        Fee fee2 = new Fee("FEE_TEST_002", student2, 15000, 10000);

        // 1. ADD TESTS
        System.out.println("\n--- ADD TESTS ---");

        check("Add fee for STU001", service.addFee(fee1));
        check("Add fee for STU002", service.addFee(fee2));

        check("Duplicate Fee ID rejected", !service.addFee(fee1));

        Fee missingStudent = new Fee(
                "FEE_TEST_003",
                new Student(0, "Missing", 20, "", "",
                        "STU999", "CSE", "A"),
                10000, 2000
        );

        check("Missing student rejected", !service.addFee(missingStudent));

        // 2. SEARCH TESTS
        System.out.println("\n--- SEARCH TESTS ---");

        Fee searchedFee = service.searchFee("FEE_TEST_001");

        check("Search existing fee", searchedFee != null);

        check("Search returns correct fee ID",
                searchedFee != null &&
                searchedFee.getFeeID().equals("FEE_TEST_001"));

        check("Search returns correct student",
                searchedFee != null &&
                searchedFee.getAssignedStudent() != null &&
                searchedFee.getAssignedStudent().getStudentID().equals("STU001"));

        check("Search returns correct total amount",
                searchedFee != null &&
                searchedFee.getTotalAmount() == 10000);

        check("Search returns correct paid amount",
                searchedFee != null &&
                searchedFee.getPaidAmount() == 4000);

        check("Search unknown fee returns null",
                service.searchFee("FEE_UNKNOWN") == null);

        check("Empty Fee ID rejected",
                service.searchFee("   ") == null);

        // 3. DUE AMOUNT TEST
        System.out.println("\n--- DUE AMOUNT TEST ---");

        check("Due amount is calculated correctly",
                searchedFee != null &&
                searchedFee.getDueAmount() == 6000);

        // 4. UPDATE TESTS
        System.out.println("\n--- UPDATE TESTS ---");

        Fee updatedFee = new Fee(
                "FEE_TEST_001", student1, 12000, 7000
        );

        check("Update existing fee", service.updateFee(updatedFee));

        Fee updatedSearch = service.searchFee("FEE_TEST_001");

        check("Updated total amount is correct",
                updatedSearch != null &&
                updatedSearch.getTotalAmount() == 12000);

        check("Updated paid amount is correct",
                updatedSearch != null &&
                updatedSearch.getPaidAmount() == 7000);

        Fee missingUpdate = new Fee(
                "FEE_UNKNOWN", student1, 10000, 5000
        );

        check("Update missing fee rejected",
                !service.updateFee(missingUpdate));

        Fee missingStudentUpdate = new Fee(
                "FEE_TEST_001",
                new Student(0, "Missing", 20, "", "",
                        "STU999", "CSE", "A"),
                10000, 5000
        );

        check("Update with missing student rejected",
                !service.updateFee(missingStudentUpdate));

        // 5. INVALID AMOUNT TESTS
        System.out.println("\n--- VALIDATION TESTS ---");

        try {
            service.addFee(new Fee(
                    "FEE_INVALID_001", student1, -100, 0
            ));
            check("Negative total amount rejected", false);
        } catch (InvalidFeeException e) {
            check("Negative total amount rejected", true);
        }

        try {
            service.addFee(new Fee(
                    "FEE_INVALID_002", student1, 1000, -100
            ));
            check("Negative paid amount rejected", false);
        } catch (InvalidFeeException e) {
            check("Negative paid amount rejected", true);
        }

        try {
            service.addFee(new Fee(
                    "FEE_INVALID_003", student1, 1000, 1500
            ));
            check("Paid amount exceeding total rejected", false);
        } catch (InvalidFeeException e) {
            check("Paid amount exceeding total rejected", true);
        }

        try {
            service.addFee(new Fee(
                    "FEE_INVALID_004", student1, Double.NaN, 0
            ));
            check("NaN amount rejected", false);
        } catch (InvalidFeeException e) {
            check("NaN amount rejected", true);
        }

        try {
            service.addFee(new Fee(
                    "FEE_INVALID_005", student1,
                    Double.POSITIVE_INFINITY, 0
            ));
            check("Infinite amount rejected", false);
        } catch (InvalidFeeException e) {
            check("Infinite amount rejected", true);
        }

        // 6. DELETE TESTS
        System.out.println("\n--- DELETE TESTS ---");

        check("Delete existing fee",
                service.deleteFee("FEE_TEST_001"));

        check("Deleted fee cannot be searched",
                service.searchFee("FEE_TEST_001") == null);

        check("Delete unknown fee rejected",
                !service.deleteFee("FEE_UNKNOWN"));

        check("Empty Fee ID rejected for deletion",
                !service.deleteFee("   "));

        // 7. CLEANUP
        System.out.println("\n--- CLEANUP ---");

        check("Cleanup second test fee",
                service.deleteFee("FEE_TEST_002"));

        // FINAL SUMMARY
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
