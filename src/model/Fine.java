package model;

import java.io.Serializable;

public class Fine implements Serializable {

    private static final long serialVersionUID = 1L;

    private String studentId;
    private int issueId;
    private double amount;
    private boolean paid;

    // Default Constructor
    public Fine() {

    }

    // Parameterized Constructor
    public Fine(String studentId, int issueId, double amount) {
        this.studentId = studentId;
        this.issueId = issueId;
        this.amount = amount;
        this.paid = false;
    }

    // Getters

    public String getStudentId() {
        return studentId;
    }

    public int getIssueId() {
        return issueId;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isPaid() {
        return paid;
    }

    // Setters

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setIssueId(int issueId) {
        this.issueId = issueId;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    // Collect Fine

    public void payFine() {
        this.paid = true;
    }

    // Display Fine Details

    public void displayFine() {

        System.out.println("\n========== FINE DETAILS ==========");

        System.out.println("Student ID : " + studentId);
        System.out.println("Issue ID   : " + issueId);
        System.out.println("Fine       : Rs." + amount);
        System.out.println("Paid       : " + (paid ? "YES" : "NO"));

        System.out.println("==================================");
    }

    @Override
    public String toString() {

        return "\n=====================================\n"
                + "Student ID : " + studentId + "\n"
                + "Issue ID   : " + issueId + "\n"
                + "Fine       : Rs." + amount + "\n"
                + "Paid       : " + (paid ? "YES" : "NO") + "\n"
                + "=====================================";
    }
}