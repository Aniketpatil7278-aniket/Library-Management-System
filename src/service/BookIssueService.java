package service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

import file.FileHandler;
import model.Book;
import model.BookIssue;
import model.Student;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BookIssueService {

    // Issue ID -> Book Issue
    private HashMap<Integer, BookIssue> issuedBooks =
            FileHandler.loadIssuedBooks();

    // Student ID -> Borrowed Books
    private HashMap<String, ArrayList<Book>> borrowedBooks =
            FileHandler.loadBorrowedBooks();

    // Generate Issue ID
    private int issueCounter = 1;

    // Constructor
    public BookIssueService() {

        if (issuedBooks == null) {
            issuedBooks = new HashMap<>();
        }

        if (borrowedBooks == null) {
            borrowedBooks = new HashMap<>();
        }

        // Generate next Issue ID
        if (!issuedBooks.isEmpty()) {

            for (Integer id : issuedBooks.keySet()) {

                if (id >= issueCounter) {
                    issueCounter = id + 1;
                }
            }
        }
    }

    // _______________________Issue Book____________________

    public void issueBook(Student student, Book book) {

        if (student == null || book == null) {

            System.out.println("Invalid Student or Book.");
            return;
        }

        // Check Book Availability

        if (book.getAvailableQuantity() <= 0) {

            System.out.println("Book is not available.");
            return;
        }

        // Create Book Issue

        BookIssue issue = new BookIssue(
                issueCounter,
                student.getStudentId(),
                book.getBookId()
        );

        // Store Issue Details

        issuedBooks.put(issueCounter, issue);

        issueCounter++;

        // Reduce Available Quantity

        book.issueBook();

        // Store Borrowed Book

        borrowedBooks.putIfAbsent(
                student.getStudentId(),
                new ArrayList<>()
        );

        borrowedBooks.get(student.getStudentId()).add(book);

        // Save Data

        FileHandler.saveIssuedBooks(issuedBooks);

        FileHandler.saveBorrowedBooks(borrowedBooks);

        System.out.println("\n=================================");
        System.out.println("Book Issued Successfully.");
        System.out.println("Issue ID  : " + issue.getIssueId());
        System.out.println("Book ID   : " + book.getBookId());
        System.out.println("Book Name : " + book.getTitle());
        System.out.println("Issue Date: " + issue.getIssueDate());
        System.out.println("Due Date  : " + issue.getDueDate());
        System.out.println("=================================");
    }
    
 //______________________ Return Book____________________

 public void returnBook(String studentId, int bookId) {

     BookIssue issue = null;

     // Find issued book
     for (BookIssue b : issuedBooks.values()) {

         if (b.getStudentId().equals(studentId)
                 && b.getBookId() == bookId
                 && !b.isReturned()) {

             issue = b;
             break;
         }
     }

     if (issue == null) {

         System.out.println("Book Issue Record Not Found.");
         return;
     }

     // Mark as returned
     issue.setReturned(true);

     issue.setReturnDate(LocalDate.now());

     // Restore available quantity
     ArrayList<Book> list = borrowedBooks.get(studentId);

     if (list != null) {

         for (Book book : list) {

             if (book.getBookId() == bookId) {

                 book.returnBook();
                 list.remove(book);
                 break;
             }
         }
     }

     // Save updated files
     FileHandler.saveIssuedBooks(issuedBooks);

     FileHandler.saveBorrowedBooks(borrowedBooks);

     System.out.println("\n==================================");
     System.out.println("Book Returned Successfully.");
     System.out.println("Issue ID    : " + issue.getIssueId());
     System.out.println("Book ID     : " + issue.getBookId());
     System.out.println("Return Date : " + issue.getReturnDate());
     System.out.println("==================================");
 }
    
//_____________________Due Date Reminder____________________

public void dueDateReminder() {

  System.out.println("\n========== DUE DATE REMINDER ==========");

  boolean found = false;

  for (BookIssue issue : issuedBooks.values()) {

      if (!issue.isReturned()) {

          LocalDate today = LocalDate.now();

          if (!today.isBefore(issue.getDueDate())) {

              System.out.println("--------------------------------");
              System.out.println("Issue ID   : " + issue.getIssueId());
              System.out.println("Student ID : " + issue.getStudentId());
              System.out.println("Book ID    : " + issue.getBookId());
              System.out.println("Due Date   : " + issue.getDueDate());
              System.out.println("--------------------------------");

              found = true;
          }
      }
  }

  if (!found) {
      System.out.println("No Due Books Found.");
  }
}


//_____________Display Student Borrowed Books_____________

public void displayStudentBooks(String studentId) {

  ArrayList<Book> books = borrowedBooks.get(studentId);

  if (books == null || books.isEmpty()) {

      System.out.println("No Borrowed Books.");
      return;
  }

  System.out.println("\n========== BORROWED BOOKS ==========");

  for (Book book : books) {

      System.out.println(book);
  }
}


//____________________Generate Report________________

public void generateReport() {

  System.out.println("\n========== LIBRARY REPORT ==========");

  System.out.println("Total Issued Books : " + issuedBooks.size());

  int borrowed = 0;

  for (BookIssue issue : issuedBooks.values()) {

      if (!issue.isReturned()) {
          borrowed++;
      }
  }

  System.out.println("Currently Borrowed : " + borrowed);
  System.out.println("Returned Books     : " + (issuedBooks.size() - borrowed));

}


//___________________Display All Issued Books__________________

public void displayIssuedBooks() {

  if (issuedBooks.isEmpty()) {

      System.out.println("No Issued Books.");
      return;
  }

  System.out.println("\n========== ISSUED BOOKS ==========");

  for (BookIssue issue : issuedBooks.values()) {

      System.out.println(issue);
  }
}


//___________________Display Borrowed Books________________

public void displayBorrowedBooks() {

  if (borrowedBooks.isEmpty()) {

      System.out.println("No Borrowed Books.");
      return;
  }

  System.out.println("\n========== BORROWED BOOK DETAILS ==========");

  for (String studentId : borrowedBooks.keySet()) {

      System.out.println("\nStudent ID : " + studentId);

      ArrayList<Book> list = borrowedBooks.get(studentId);

      for (Book book : list) {

          System.out.println(book);
      }
  }
}

//Total Issued Books
public int totalIssuedBooks() {

 return issuedBooks.size();
}


//Total Borrowed Books

public int totalBorrowedBooks() {

 int total = 0;

 for (ArrayList<Book> books : borrowedBooks.values()) {

     total += books.size();
 }

 return total;
}


//Check Whether Student Has Borrowed Books

public boolean hasBorrowedBooks(String studentId) {

 ArrayList<Book> books = borrowedBooks.get(studentId);

 return books != null && !books.isEmpty();
}


//Get Issued Book By Issue ID

public BookIssue getIssuedBook(int issueId) {

 return issuedBooks.get(issueId);
}


//Get Borrowed Books of Student
public ArrayList<Book> getBorrowedBooks(String studentId) {

 return borrowedBooks.getOrDefault(studentId, new ArrayList<>());
}


//Get All Issued Books
public HashMap<Integer, BookIssue> getIssuedBooks() {

 return issuedBooks;
}

//Get All Borrowed Books

public HashMap<String, ArrayList<Book>> getBorrowedBooks() {

 return borrowedBooks;
}


//Save All Data

public void saveData() {

 FileHandler.saveIssuedBooks(issuedBooks);
 FileHandler.saveBorrowedBooks(borrowedBooks);
}


//Reload Data From Files

public void reloadData() {

 issuedBooks = FileHandler.loadIssuedBooks();
 borrowedBooks = FileHandler.loadBorrowedBooks();

 if (issuedBooks == null) {
     issuedBooks = new HashMap<>();
 }

 if (borrowedBooks == null) {
     borrowedBooks = new HashMap<>();
 }
}


//Display Summary

public void displaySummary() {

 System.out.println("\n========== LIBRARY SUMMARY ==========");

 System.out.println("Total Issued Books   : " + totalIssuedBooks());
 System.out.println("Total Borrowed Books : " + totalBorrowedBooks());
 System.out.println("Total Students       : " + borrowedBooks.size());

 System.out.println("=====================================");
}

//_____________Calculate Fine__________
//Fine = ₹10 per day after due date

public double calculateFine(int issueId) {

 BookIssue issue = issuedBooks.get(issueId);

 if (issue == null) {
     return 0;
 }

 // If already returned, c
 LocalDate endDate;

 if (issue.isReturned()) {
     endDate = issue.getReturnDate();
 } else {
     endDate = LocalDate.now();
 }

 // No fine if returned before due date
 if (!endDate.isAfter(issue.getDueDate())) {
     return 0;
 }

 long lateDays = java.time.temporal.ChronoUnit.DAYS.between(
         issue.getDueDate(),
         endDate
 );

 return lateDays * 10.0;   // ₹10 per day
}
    
    
    

}