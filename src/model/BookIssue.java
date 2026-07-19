package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BookIssue implements Serializable {

    private static final long serialVersionUID = 1L;

    private int issueId;
    private String studentId;
    private int bookId;

    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    private double fine;
    private boolean returned;

    // Default Constructor
    public BookIssue() {

    }

    // Parameterized Constructor
    public BookIssue(int issueId, String studentId, int bookId) {

        this.issueId = issueId;
        this.studentId = studentId;
        this.bookId = bookId;

        this.issueDate = LocalDate.now();
        this.dueDate = issueDate.plusDays(15);   // 15 days issue period
        this.returnDate = null;

        this.fine = 0;
        this.returned = false;
    }

    // Parameterized Constructor (Used while loading from file)

    public BookIssue(int issueId,
                     String studentId,
                     int bookId,
                     LocalDate issueDate,
                     LocalDate dueDate,
                     LocalDate returnDate,
                     double fine,
                     boolean returned) {

        this.issueId = issueId;
        this.studentId = studentId;
        this.bookId = bookId;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.fine = fine;
        this.returned = returned;
    }

    // _________________Getters________________
    public int getIssueId() {
        return issueId;
    }

    public String getStudentId() {
        return studentId;
    }

    public int getBookId() {
        return bookId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public double getFine() {
        return fine;
    }

    public boolean isReturned() {
        return returned;
    }

    //_____________________ Setters__________________
    public void setIssueId(int issueId) {
        this.issueId = issueId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public void setFine(double fine) {
        this.fine = fine;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    //_________________________ Return Book___________________
    public void returnBook() {

        this.returnDate = LocalDate.now();
        this.returned = true;
    }

    //_________________________ Renew Book______________________
    public void renewBook() {

        dueDate = dueDate.plusDays(15);
    }

    
    //__________________ Calculate Fine___________
     public double calculateFine() {

        LocalDate checkDate;

        if (returned) {
            checkDate = returnDate;
        } else {
            checkDate = LocalDate.now();
        }

        if (checkDate.isAfter(dueDate)) {

            long days = ChronoUnit.DAYS.between(dueDate, checkDate);

            fine = days * 10; // 10 per day after due date

        } else {

            fine = 0;
        }

        return fine;
    }


    //____________________ Display Issue Details____________________
    public void displayIssue() {

        System.out.println("\n========== BOOK ISSUE DETAILS ==========");

        System.out.println("Issue ID      : " + issueId);
        System.out.println("Student ID    : " + studentId);
        System.out.println("Book ID       : " + bookId);
        System.out.println("Issue Date    : " + issueDate);
        System.out.println("Due Date      : " + dueDate);
        System.out.println("Return Date   : " + returnDate);
        System.out.println("Fine          : Rs." + fine);
        System.out.println("Returned      : " + returned);

        System.out.println("========================================");
    }

    @Override
    public String toString() {

        return "\n=========================================\n"
                + "Issue ID      : " + issueId + "\n"
                + "Student ID    : " + studentId + "\n"
                + "Book ID       : " + bookId + "\n"
                + "Issue Date    : " + issueDate + "\n"
                + "Due Date      : " + dueDate + "\n"
                + "Return Date   : " + returnDate + "\n"
                + "Fine          : Rs." + fine + "\n"
                + "Returned      : " + returned + "\n"
                + "=========================================";
    }
}