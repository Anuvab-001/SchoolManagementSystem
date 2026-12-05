
package com.school.service;

import com.school.model.Fee;
import com.school.model.Student;
import com.school.exception.InvalidFeeException;
import com.school.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FeeService {

    public boolean addFee(Fee fee) throws InvalidFeeException {

        if (fee == null) {
            System.out.println("Invalid fee information!");
            return false;
        }

        if (!Double.isFinite(fee.getTotalAmount()) ||
            !Double.isFinite(fee.getPaidAmount())) {
            throw new InvalidFeeException("Invalid monetary amount!");
        }

        if (fee.getFeeID() == null ||
            fee.getFeeID().trim().isEmpty()) {
            System.out.println("Fee ID cannot be empty!");
            return false;
        }

        if (fee.getAssignedStudent() == null) {
            System.out.println("A student must be assigned!");
            return false;
        }

        if (fee.getTotalAmount() < 0) {
            throw new InvalidFeeException("Total amount cannot be negative!");
        }

        if (fee.getPaidAmount() < 0) {
            throw new InvalidFeeException("Paid amount cannot be negative!");
        }

        if (fee.getPaidAmount() > fee.getTotalAmount()) {
            throw new InvalidFeeException("Paid amount cannot exceed total amount!");
        }

        String sql = """
            INSERT INTO fees
            (fee_id, student_id, total_amount, paid_amount)
            SELECT ?, id, ?, ?
            FROM students
            WHERE student_id = ?
            """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, fee.getFeeID().trim());
            statement.setDouble(2, fee.getTotalAmount());
            statement.setDouble(3, fee.getPaidAmount());
            statement.setString(4, fee.getAssignedStudent().getStudentID());

            int rowsInserted = statement.executeUpdate();

            if (rowsInserted == 1) {
                System.out.println("Fee added successfully!");
                return true;
            }

            System.out.println("Student not found!");
            return false;

        } catch (SQLException e) {
            if ("23000".equals(e.getSQLState())) {
                System.out.println("Duplicate Fee ID or database constraint violation!");
            } else {
                System.out.println("Database error while adding fee: " + e.getMessage());
            }
            return false;
        }
    }

    public Fee searchFee(String feeID) {

        if (feeID == null || feeID.trim().isEmpty()) {
            System.out.println("Fee ID cannot be empty!");
            return null;
        }

        String sql = """
            SELECT f.fee_id, f.total_amount, f.paid_amount,
                   s.id AS student_db_id, s.student_id,
                   s.name, s.age, s.email, s.phone,
                   s.class_name, s.section
            FROM fees f
            LEFT JOIN students s ON f.student_id = s.id
            WHERE f.fee_id = ?
            """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, feeID.trim());

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    Student student = null;

                    if (resultSet.getObject("student_db_id") != null) {

                        student = new Student(
                            resultSet.getInt("student_db_id"),
                            resultSet.getString("name"),
                            resultSet.getInt("age"),
                            resultSet.getString("email"),
                            resultSet.getString("phone"),
                            resultSet.getString("student_id"),
                            resultSet.getString("class_name"),
                            resultSet.getString("section")
                        );
                    }

                    Fee fee = new Fee(
                        resultSet.getString("fee_id"),
                        student,
                        resultSet.getDouble("total_amount"),
                        resultSet.getDouble("paid_amount")
                    );

                    System.out.println("Fee found successfully!");
                    return fee;
                }

                System.out.println("Fee not found!");
                return null;
            }

        } catch (SQLException e) {
            System.out.println("Database error while searching fee: " + e.getMessage());
            return null;
        }
    }

    public boolean updateFee(Fee fee) throws InvalidFeeException {

        if (fee == null) {
            System.out.println("Invalid fee information!");
            return false;
        }

        if (!Double.isFinite(fee.getTotalAmount()) ||
            !Double.isFinite(fee.getPaidAmount())) {
            throw new InvalidFeeException("Invalid monetary amount!");
        }

        if (fee.getFeeID() == null ||
            fee.getFeeID().trim().isEmpty()) {
            System.out.println("Fee ID cannot be empty!");
            return false;
        }

        if (fee.getAssignedStudent() == null) {
            System.out.println("A student must be assigned!");
            return false;
        }

        if (fee.getTotalAmount() < 0) {
            throw new InvalidFeeException("Total amount cannot be negative!");
        }

        if (fee.getPaidAmount() < 0) {
            throw new InvalidFeeException("Paid amount cannot be negative!");
        }

        if (fee.getPaidAmount() > fee.getTotalAmount()) {
            throw new InvalidFeeException("Paid amount cannot exceed total amount!");
        }

        String sql = """
            UPDATE fees f
            JOIN students s ON s.student_id = ?
            SET f.student_id = s.id,
                f.total_amount = ?,
                f.paid_amount = ?
            WHERE f.fee_id = ?
            """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, fee.getAssignedStudent().getStudentID());
            statement.setDouble(2, fee.getTotalAmount());
            statement.setDouble(3, fee.getPaidAmount());
            statement.setString(4, fee.getFeeID().trim());

            int rowsUpdated = statement.executeUpdate();

            if (rowsUpdated == 1) {
                System.out.println("Fee updated successfully!");
                return true;
            }

            System.out.println("Fee or assigned student not found!");
            return false;

        } catch (SQLException e) {
            System.out.println("Database error while updating fee: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteFee(String feeID) {

        if (feeID == null || feeID.trim().isEmpty()) {
            System.out.println("Fee ID cannot be empty!");
            return false;
        }

        String sql = "DELETE FROM fees WHERE fee_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, feeID.trim());

            int rowsDeleted = statement.executeUpdate();

            if (rowsDeleted == 1) {
                System.out.println("Fee deleted successfully!");
                return true;
            }

            System.out.println("Fee not found!");
            return false;

        } catch (SQLException e) {
            System.out.println("Database error while deleting fee: " + e.getMessage());
            return false;
        }
    }
}
