package service;

import model.BookIssue;

public class FineService {

    // Fine per day
    private static final double FINE_PER_DAY = 10.0;

    private BookIssueService bookIssueService;

    // Constructor
    public FineService(BookIssueService bookIssueService) {
        this.bookIssueService = bookIssueService;
    }

    // Calculate Fine

    public double calculateFine(int issueId) {

        return bookIssueService.calculateFine(issueId);

    }

    // Display Fine

    public void displayFine(int issueId) {

        BookIssue issue = bookIssueService.getIssuedBook(issueId);

        if (issue == null) {

            System.out.println("Issue Record Not Found.");
            return;
        }

        double fine = calculateFine(issueId);

        System.out.println("\n========== FINE DETAILS ==========");
        System.out.println("Issue ID      : " + issue.getIssueId());
        System.out.println("Student ID    : " + issue.getStudentId());
        System.out.println("Book ID       : " + issue.getBookId());
        System.out.println("Due Date      : " + issue.getDueDate());

        if (issue.isReturned()) {
            System.out.println("Return Date   : " + issue.getReturnDate());
        } else {
            System.out.println("Return Date   : Not Returned");
        }

        System.out.println("Fine Amount   : ₹" + fine);
        System.out.println("==================================");
    }

    // Collect Fine

    public void collectFine(int issueId) {

        BookIssue issue = bookIssueService.getIssuedBook(issueId);

        if (issue == null) {

            System.out.println("Issue Record Not Found.");
            return;
        }

        double fine = calculateFine(issueId);

        if (fine == 0) {

            System.out.println("No Fine Pending.");
            return;
        }

        System.out.println("\n₹" + fine + " Fine Collected Successfully.");
    }

    // Get Fine Per Day

    public double getFinePerDay() {

        return FINE_PER_DAY;
    }
}