
package com.school.model;

public class Fee {
 private String feeID;
 private Student assignedStudent;
 private double totalAmount;
 private double paidAmount;
 public Fee(String feeID,Student assignedStudent,double totalAmount,double paidAmount)
 {
     this.feeID=feeID;
     this.assignedStudent=assignedStudent;
     this.totalAmount=totalAmount;
     this.paidAmount=paidAmount;
 }
 public void setFeeID(String feeID) {
        this.feeID = feeID;
    }

    public void setAssignedStudent(Student assignedStudent) {
        this.assignedStudent = assignedStudent;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void setPaidAmount(double paidAmount) {
        this.paidAmount = paidAmount;
    }

    public String getFeeID() {
        return feeID;
    }

    public Student getAssignedStudent() {
        return assignedStudent;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public double getDueAmount() {
        return totalAmount - paidAmount;
    }

   public void displayFeeDetails() {
    System.out.println("Fee ID: " + feeID);

    if (assignedStudent == null) {
        System.out.println("Student: Not Assigned");
        System.out.println("Student ID: Not Assigned");
    }
    else {
        System.out.println("Student: " + assignedStudent.getName());
        System.out.println("Student ID: " + assignedStudent.getStudentID());
    }

    System.out.println("Total Amount: " + totalAmount);
    System.out.println("Paid Amount: " + paidAmount);
    System.out.println("Due Amount: " + getDueAmount());
}
}
