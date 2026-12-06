
package com.school;

import com.school.model.User;
import com.school.model.Student;
import com.school.model.Fee;
import com.school.service.AuthService;
import com.school.service.FeeService;

public class AuthServiceTest {

    private static void check(String testName, boolean passed) {
        System.out.println(testName + ": " +
                (passed ? "PASSED" : "FAILED"));
    }

    private static boolean close(double actual, double expected) {
        return Math.abs(actual - expected) < 0.001;
    }

    public static void main(String[] args) {

        AuthService authService = new AuthService();
        FeeService feeService = new FeeService();

        System.out.println("========== STUDENT LOGIN ==========");

        // 1. Authenticate student
        User studentUser = authService.login(
                "STU001",
                "StudentTest123"
        );

        if (studentUser == null) {
            System.out.println("Login failed. Stopping tests.");
            return;
        }

        check("Student login",
                "STUDENT".equalsIgnoreCase(studentUser.getRole()));

        if (!(studentUser.getLinkedPerson() instanceof Student student)) {
            System.out.println("Student profile not loaded!");
            return;
        }

        check("Linked student profile",
                "STU001".equals(student.getStudentID()));

        System.out.println("\n========== LOAD MY FEE ==========");

        // 2. Retrieve the student's own fee
        Fee fee = feeService.searchMyFee(studentUser);

        if (fee == null) {
            System.out.println("Fee record not found. Stopping tests.");
            return;
        }

        check("Correct fee record",
                "FEE_STU001_TEST".equals(fee.getFeeID()));

        System.out.println("Initial Paid: " + fee.getPaidAmount());
        System.out.println("Initial Due: " + fee.getDueAmount());

        double initialPaid = fee.getPaidAmount();
        double initialDue = fee.getDueAmount();

        System.out.println("\n========== VALID PAYMENT TEST ==========");

        // 3. Make a valid payment of 5000
        double paymentAmount = 5000.00;

        if (initialDue < paymentAmount) {
            System.out.println("Insufficient due amount for this test.");
            return;
        }

        boolean paymentSuccess =
                feeService.payFee(studentUser, paymentAmount);

        check("Payment of 5000 accepted", paymentSuccess);

        // 4. Retrieve updated fee information
        Fee afterPayment = feeService.searchMyFee(studentUser);

        if (afterPayment == null) {
            System.out.println("Could not retrieve updated fee.");
            return;
        }

        double expectedPaid = initialPaid + paymentAmount;
        double expectedDue = initialDue - paymentAmount;

        System.out.println("Updated Paid: " +
                afterPayment.getPaidAmount());

        System.out.println("Updated Due: " +
                afterPayment.getDueAmount());

        check("Paid amount updated correctly",
                paymentSuccess &&
                close(afterPayment.getPaidAmount(), expectedPaid));

        check("Due amount updated correctly",
                paymentSuccess &&
                close(afterPayment.getDueAmount(), expectedDue));

        System.out.println("\n========== OVERPAYMENT TEST ==========");

        // 5. Try paying more than the remaining due
        double excessiveAmount =
                afterPayment.getDueAmount() + 1.00;

        boolean excessivePayment =
                feeService.payFee(studentUser, excessiveAmount);

        check("Excessive payment rejected", !excessivePayment);

        System.out.println("\n========== INVALID PAYMENT TESTS ==========");

        // 6. Zero payment
        boolean zeroPayment =
                feeService.payFee(studentUser, 0.00);

        check("Zero payment rejected", !zeroPayment);

        // 7. Negative payment
        boolean negativePayment =
                feeService.payFee(studentUser, -100.00);

        check("Negative payment rejected", !negativePayment);

        // 8. More than two decimal places
        boolean decimalPayment =
                feeService.payFee(studentUser, 1.234);

        check("Excess decimal places rejected", !decimalPayment);

        System.out.println("\n========== FINAL BALANCE VERIFICATION ==========");

        // 9. Confirm failed payments did not change the balance
        Fee finalFee = feeService.searchMyFee(studentUser);

        if (finalFee == null) {
            System.out.println("Final fee retrieval failed!");
            return;
        }

        System.out.println("Final Paid: " +
                finalFee.getPaidAmount());

        System.out.println("Final Due: " +
                finalFee.getDueAmount());

        check("Failed payments did not change paid amount",
                close(finalFee.getPaidAmount(),
                        afterPayment.getPaidAmount()));

        check("Failed payments did not change due amount",
                close(finalFee.getDueAmount(),
                        afterPayment.getDueAmount()));

        System.out.println("\n========== TESTS COMPLETED ==========");
    }
}
