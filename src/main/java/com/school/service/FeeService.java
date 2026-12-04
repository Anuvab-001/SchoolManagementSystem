
package com.school.service;
import com.school.model.Fee;

public class FeeService {
    public boolean addFee(Fee fee) {

    if (fee == null) {
        System.out.println("Invalid fee information!");
        return false;
    }
    if (!Double.isFinite(fee.getTotalAmount()) ||
    !Double.isFinite(fee.getPaidAmount())) {
    System.out.println("Invalid monetary amount!");
    return false;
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
        System.out.println("Total amount cannot be negative!");
        return false;
    }

    if (fee.getPaidAmount() < 0) {
        System.out.println("Paid amount cannot be negative!");
        return false;
    }

    if (fee.getPaidAmount()>fee.getTotalAmount()) {
        System.out.println("Paid amount cannot exceed total amount!");
        return false;
    }

    // Database insertion needed
    return false;
}
    public Fee searchFee(String feeID)
    {
        if((feeID==null)||feeID.trim().isEmpty())
        {
         System.out.println("Fee ID cannot be empty!");
         return null;
        }
        //database
        return null;
    }
   public boolean updateFee(Fee fee) {

    if (fee == null) {
        System.out.println("Invalid fee information!");
        return false;
    }
    if (!Double.isFinite(fee.getTotalAmount()) ||
    !Double.isFinite(fee.getPaidAmount())) {
    System.out.println("Invalid monetary amount!");
    return false;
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
        System.out.println("Total amount cannot be negative!");
        return false;
    }
    if (fee.getPaidAmount() < 0) {
        System.out.println("Paid amount cannot be negative!");
        return false;
    }
    if (fee.getPaidAmount() > fee.getTotalAmount()) {
        System.out.println("Paid amount cannot exceed total amount!");
        return false;
    }
    // Database update 
    return false;
} 
   public boolean deleteFee(String feeID) {
    if (feeID == null || feeID.trim().isEmpty()) {
        System.out.println("Fee ID cannot be empty!");
        return false;
    }
    // Database deletion 
    return false;
}
}
