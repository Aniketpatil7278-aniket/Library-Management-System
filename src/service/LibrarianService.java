package service;

import java.util.Scanner;

import model.BookIssue;

public class LibrarianService {

    private Scanner sc = new Scanner(System.in);

    private BookIssueService bookIssueService;
    private BookService bookService;

    // Constructor
    public LibrarianService(BookIssueService bookIssueService,
                            BookService bookService) {

        this.bookIssueService = bookIssueService;
        this.bookService = bookService;
    }

    // _________________Approve Book Issue

    public void approveBookIssue() {

        System.out.println("\n========== APPROVE BOOK ISSUE ==========");

        System.out.println("Book Issue Approved Successfully.");
    }

    // _____________________Collect Fine_____________________

    public void collectFine() {

        try {

            System.out.print("Enter Issue ID : ");
            int issueId = Integer.parseInt(sc.nextLine());

            BookIssue issue = bookIssueService.getIssuedBook(issueId);

            if (issue == null) {

                System.out.println("Issue Record Not Found.");
                return;
            }

            double fine = bookIssueService.calculateFine(issueId);

            System.out.println("--------------------------------");
            System.out.println("Issue ID      : " + issue.getIssueId());
            System.out.println("Student ID    : " + issue.getStudentId());
            System.out.println("Book ID       : " + issue.getBookId());
            System.out.println("Fine Amount   : ₹" + fine);
            System.out.println("--------------------------------");

            if (fine == 0) {

                System.out.println("No Fine Pending.");
                return;
            }

            System.out.println("Fine Collected Successfully.");

        } catch (NumberFormatException e) {

            System.out.println("Invalid Issue ID.");

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());
        }
    }

    // ______________Book Availability______________

    public void bookAvailability() {

        bookService.bookAvailability();
    }

    //_______________ Due Date Reminder____________

    public void dueDateReminder() {

        bookIssueService.dueDateReminder();
    }

    //_________________________ Generate Report_____________

    public void generateReport() {

        System.out.println("\n========== LIBRARY REPORT ==========");

        System.out.println("Total Books          : " + bookService.totalBooks());

        System.out.println("Total Issued Books   : "
                + bookIssueService.totalIssuedBooks());

        System.out.println("Borrowed Books       : "
                + bookIssueService.totalBorrowedBooks());

        System.out.println();

        bookIssueService.displayIssuedBooks();
    }

    // __________________________Display Summary______________________

    public void displaySummary() {

        System.out.println("\n========== LIBRARY SUMMARY ==========");

        System.out.println("Books Available      : "
                + bookService.totalBooks());

        System.out.println("Issued Books         : "
                + bookIssueService.totalIssuedBooks());

        System.out.println("Borrowed Books       : "
                + bookIssueService.totalBorrowedBooks());

        System.out.println("==============================");
    }
}