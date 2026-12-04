
package com.school.service;
import com.school.model.Fee;
import com.school.exception.InvalidFeeException;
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
