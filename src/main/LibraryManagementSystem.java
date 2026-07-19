package main;

import java.util.Scanner;

import service.AdminService;
import service.BookIssueService;
import service.BookService;
import service.LibrarianService;
import service.StudentService;

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Services
        BookService bookService = new BookService();
        StudentService studentService = new StudentService();
        BookIssueService bookIssueService =
                new BookIssueService(studentService, bookService);

        LibrarianService librarianService =
                new LibrarianService(bookIssueService, bookService);

        AdminService adminService =
                new AdminService(bookService,
                        studentService,
                        bookIssueService);

        int choice;

        do {

            System.out.println("\n====================================");
            System.out.println("   LIBRARY MANAGEMENT SYSTEM");
            System.out.println("====================================");
            System.out.println("1. Admin");
            System.out.println("2. Student");
            System.out.println("3. Librarian");
            System.out.println("4. Exit");
            System.out.print("Enter Choice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:

                    if (adminService.login()) {

                        adminMenu(sc, adminService);
                    }

                    break;

                case 2:

                    studentMenu(sc,
                            studentService,
                            bookService,
                            bookIssueService);

                    break;

                case 3:

                    librarianMenu(sc, librarianService);

                    break;

                case 4:

                    System.out.println("\nThank You...");
                    break;

                default:

                    System.out.println("Invalid Choice.");
            }

        } while (choice != 4);

        sc.close();
    }

    // ==============================
    // ADMIN MENU
    // ==============================

    public static void adminMenu(Scanner sc,
                                 AdminService adminService) {

        int choice;

        do {

            System.out.println("\n========== ADMIN MENU ==========");
            System.out.println("1. Add Book");
            System.out.println("2. Update Book");
            System.out.println("3. Delete Book");
            System.out.println("4. Search Book");
            System.out.println("5. View All Books");
            System.out.println("6. View All Students");
            System.out.println("7. View Issued Books");
            System.out.println("8. Generate Report");
            System.out.println("9. Logout");
            System.out.print("Enter Choice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    adminService.addBook();
                    break;

                case 2:
                    adminService.updateBook();
                    break;

                case 3:
                    adminService.deleteBook();
                    break;

                case 4:
                    adminService.searchBook();
                    break;

                case 5:
                    adminService.viewAllBooks();
                    break;

                case 6:
                    adminService.viewAllStudents();
                    break;

                case 7:
                    adminService.viewIssuedBooks();
                    break;

                case 8:
                    adminService.generateReport();
                    break;

                case 9:
                    System.out.println("Logout Successful.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 9);
    }

    // ==============================
    // STUDENT MENU
    // ==============================

    public static void studentMenu(Scanner sc,
                                   StudentService studentService,
                                   BookService bookService,
                                   BookIssueService bookIssueService) {

        int choice;

        do {

            System.out.println("\n========== STUDENT MENU ==========");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Renew Book");
            System.out.println("7. Logout");
            System.out.print("Enter Choice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    studentService.registerStudent();
                    break;

                case 2:
                    studentService.loginStudent();
                    break;

                case 3:
                    bookService.searchBook();
                    break;

                case 4:
                    bookIssueService.issueBook();
                    break;

                case 5:
                    bookIssueService.returnBook();
                    break;

                case 6:
                    bookIssueService.renewBook();
                    break;

                case 7:
                    System.out.println("Logout Successful.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 7);
    }

    // ==============================
    // LIBRARIAN MENU
    // ==============================

    public static void librarianMenu(Scanner sc,
                                     LibrarianService librarianService) {

        int choice;

        do {

            System.out.println("\n========== LIBRARIAN MENU ==========");
            System.out.println("1. Approve Book Issue");
            System.out.println("2. Collect Fine");
            System.out.println("3. Book Availability");
            System.out.println("4. Due Date Reminder");
            System.out.println("5. Generate Report");
            System.out.println("6. Exit");
            System.out.print("Enter Choice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    librarianService.approveBookIssue();
                    break;

                case 2:
                    librarianService.collectFine();
                    break;

                case 3:
                    librarianService.bookAvailability();
                    break;

                case 4:
                    librarianService.dueDateReminder();
                    break;

                case 5:
                    librarianService.generateReport();
                    break;

                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 6);
    }
}