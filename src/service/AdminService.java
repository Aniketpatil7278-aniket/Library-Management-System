package service;

import java.util.Scanner;

public class AdminService {

    private Scanner sc = new Scanner(System.in);

    // Default Admin Credentials
    private final String USERNAME = "admin";
    private final String PASSWORD = "admin@123";

    private BookService bookService;
    private StudentService studentService;
    private BookIssueService bookIssueService;

    // Constructor
    public AdminService(BookService bookService,
                        StudentService studentService,
                        BookIssueService bookIssueService) {

        this.bookService = bookService;
        this.studentService = studentService;
        this.bookIssueService = bookIssueService;
    }

    // Admin Login

    public boolean login() {

        System.out.println("\n========== ADMIN LOGIN ==========");

        System.out.print("Enter Username : ");
        String username = sc.nextLine();

        System.out.print("Enter Password : ");
        String password = sc.nextLine();

        if (USERNAME.equals(username) && PASSWORD.equals(password)) {

            System.out.println("\nLogin Successful.");
            return true;
        }

        System.out.println("Invalid Username or Password.");
        return false;
    }

    // Add Book

    public void addBook() {

        bookService.addBook();
    }

    // Update Book

    public void updateBook() {

        bookService.updateBook();
    }

    // Delete Book

    public void deleteBook() {

        bookService.deleteBook();
    }

    // Search Book

    public void searchBook() {

        bookService.searchBook();
    }

    // View All Books

    public void viewAllBooks() {

        bookService.viewAllBooks();
    }

    // View All Students

    public void viewAllStudents() {

        if (studentService.getStudents().isEmpty()) {

            System.out.println("No Students Registered.");
            return;
        }

        System.out.println("\n========== STUDENT LIST ==========");

        studentService.totalStudents();
    }

    //_______________________ View Issued Books_______________________

    public void viewIssuedBooks() {

        bookIssueService.displayIssuedBooks();
    }

    // _______________________View Borrowed Books_______________________

    public void viewBorrowedBooks() {

        bookIssueService.displayBorrowedBooks();
    }

    //_______________________ View Total Books_______________________

    public void totalBooks() {

        System.out.println("\nTotal Books : " +
                bookService.totalBooks());
    }

    //_______________________ View Total Students_______________________

    public void totalStudents() {

        System.out.println("\nTotal Students : " +
                studentService.totalStudents());
    }

    //_______________________ View Total Issued Books_______________________
    public void totalIssuedBooks() {

        System.out.println("\nTotal Issued Books : " +
                bookIssueService.totalIssuedBooks());
    }

    //_______________________ Generate Report_______________________

    public void generateReport() {

        System.out.println("\n========== LIBRARY REPORT ==========");

        System.out.println("Total Books          : " + bookService.totalBooks());
        System.out.println("Total Students       : " + studentService.totalStudents());
        System.out.println("Issued Books         : " + bookIssueService.totalIssuedBooks());
        System.out.println("Borrowed Books       : " + bookIssueService.totalBorrowedBooks());

        System.out.println("\n=====================================");
    }

    // _______________________Save All Data_______________________

    public void saveData() {

        bookIssueService.saveData();

        System.out.println("All Data Saved Successfully.");
    }

    //___________________ Reload All Data________________

    public void reloadData() {

        bookIssueService.reloadData();

        System.out.println("Data Reloaded Successfully.");
    }
}