package service;

import java.util.HashMap;
import java.util.Scanner;

import file.FileHandler;
import model.Student;
import util.Validation;
import model.Book;
import service.BookService;
import service.BookIssueService;

public class StudentService {

    private Scanner sc = new Scanner(System.in);

    // Store Students
    private HashMap<String, Student> students = FileHandler.loadStudents();

    // Logged In Student
    private Student loggedInStudent;

    // Constructor
    public StudentService() {

        if (students == null) {
            students = new HashMap<>();
        }
    }
    
    private BookService bookService;
    private BookIssueService bookIssueService;

    // Constructor
    public StudentService(BookService bookService,
                          BookIssueService bookIssueService) {

        this.bookService = bookService;
        this.bookIssueService = bookIssueService;

        students = FileHandler.loadStudents();

        if (students == null) {
            students = new HashMap<>();
        }
    }

    // _________________Student Registration__________________

    public void registerStudent() {

        System.out.println("\n========== STUDENT REGISTRATION ==========");

        try {

            // Student ID
            System.out.print("Enter Student ID (Ex : S101) : ");
            String studentId = sc.nextLine();

            if (!Validation.isValidStudentId(studentId)) {
                System.out.println("Invalid Student ID.");
                return;
            }

            if (students.containsKey(studentId)) {
                System.out.println("Student ID already exists.");
                return;
            }

            // Name
            System.out.print("Enter Student Name : ");
            String name = sc.nextLine();

            // Department
            System.out.print("Enter Department : ");
            String department = sc.nextLine();

            // Year
            System.out.print("Enter Year : ");
            int year = Integer.parseInt(sc.nextLine());

            if (!Validation.isValidYear(year)) {
                System.out.println("Invalid Year.");
                return;
            }

            // Email
            System.out.print("Enter Email : ");
            String email = sc.nextLine();

            if (!Validation.isValidEmail(email)) {
                System.out.println("Invalid Email.");
                return;
            }

            // Password
            System.out.print("Enter Password : ");
            String password = sc.nextLine();

            if (!Validation.isValidPassword(password)) {

                System.out.println("\nPassword must contain:");
                System.out.println("• Minimum 8 Characters");
                System.out.println("• One Uppercase Letter");
                System.out.println("• One Lowercase Letter");
                System.out.println("• One Digit");
                System.out.println("• One Special Character");

                return;
            }

            // Security Question
            System.out.print("Enter Security Question : ");
            String question = sc.nextLine();

            // Security Answer
            System.out.print("Enter Security Answer : ");
            String answer = sc.nextLine();

            Student student = new Student(
                    studentId,
                    name,
                    department,
                    year,
                    email,
                    password,
                    question,
                    answer
            );

            students.put(studentId, student);

            // Save to students.txt
            FileHandler.saveStudents(students);

            System.out.println("\nStudent Registered Successfully.");

        }
        catch (NumberFormatException e) {

            System.out.println("Year must be numeric.");

        }
        catch (Exception e) {

            System.out.println("Error : " + e.getMessage());
        }
    }
    
 // _______________________Student Login_____________________

 public boolean loginStudent() {

     System.out.println("\n========== STUDENT LOGIN ==========");

     try {

         System.out.print("Enter Student ID : ");
         String studentId = sc.nextLine();

         System.out.print("Enter Password : ");
         String password = sc.nextLine();

         Student student = students.get(studentId);

         if (student == null) {

             System.out.println("Student Not Found.");
             return false;
         }

         if (student.getPassword().equals(password)) {

             loggedInStudent = student;

             System.out.println("\nLogin Successful.");
             return true;
         }

         System.out.println("Incorrect Password.");
         return false;

     } catch (Exception e) {

         System.out.println("Error : " + e.getMessage());
         return false;
     }
 }


 // _____________________________View Profile_________________________

 public void viewProfile() {

     if (loggedInStudent == null) {

         System.out.println("Please Login First.");
         return;
     }

     System.out.println("\n========== STUDENT PROFILE ==========");
     System.out.println(loggedInStudent);
 }


 //______________________ Change Password___________________

 public void changePassword() {

     if (loggedInStudent == null) {

         System.out.println("Please Login First.");
         return;
     }

     try {

         System.out.print("Enter Old Password : ");
         String oldPassword = sc.nextLine();

         if (!loggedInStudent.getPassword().equals(oldPassword)) {

             System.out.println("Incorrect Old Password.");
             return;
         }

         System.out.print("Enter New Password : ");
         String newPassword = sc.nextLine();

         if (!Validation.isValidPassword(newPassword)) {

             System.out.println("\nPassword must contain:");
             System.out.println("1. Minimum 8 Characters");
             System.out.println("2. One Uppercase Letter");
             System.out.println("3. One Lowercase Letter");
             System.out.println("4. One Digit");
             System.out.println("5. One Special Character");

             return;
         }

         loggedInStudent.setPassword(newPassword);

         FileHandler.saveStudents(students);

         System.out.println("Password Changed Successfully.");

     } catch (Exception e) {

         System.out.println("Error : " + e.getMessage());
     }
 }


 //_______________________ Forgot Password____________________

 public void forgotPassword() {

     try {

         System.out.print("Enter Student ID : ");
         String studentId = sc.nextLine();

         Student student = students.get(studentId);

         if (student == null) {

             System.out.println("Student Not Found.");
             return;
         }

         System.out.println("\nSecurity Question:");
         System.out.println(student.getSecurityQuestion());

         System.out.print("Enter Security Answer : ");
         String answer = sc.nextLine();

         if (!student.getSecurityAnswer().equalsIgnoreCase(answer)) {

             System.out.println("Incorrect Security Answer.");
             return;
         }

         System.out.print("Enter New Password : ");
         String newPassword = sc.nextLine();

         if (!Validation.isValidPassword(newPassword)) {

             System.out.println("\nPassword must contain:");
             System.out.println("1. Minimum 8 Characters");
             System.out.println("2. One Uppercase Letter");
             System.out.println("3. One Lowercase Letter");
             System.out.println("4. One Digit");
             System.out.println("5. One Special Character");

             return;
         }

         student.setPassword(newPassword);

         FileHandler.saveStudents(students);

         System.out.println("Password Reset Successfully.");

     } catch (Exception e) {

         System.out.println("Error : " + e.getMessage());
     }
 }   
 
//__________________Search Books_______________

public void searchBooks() {

  if (bookService.getBooks().isEmpty()) {

      System.out.println("No Books Available.");
      return;
  }

  System.out.println("\n========== AVAILABLE BOOKS ==========");

  for (Book book : bookService.getBooks()) {

      System.out.println(book);
  }
}
 

//__________________________Issue Book_______________

public void issueBook() {

 if (loggedInStudent == null) {

     System.out.println("Please Login First.");
     return;
 }

 if (bookService.totalBooks() == 0) {

     System.out.println("No Books Available.");
     return;
 }

 searchBooks();

 try {

     System.out.print("\nEnter Book ID : ");
     int bookId = Integer.parseInt(sc.nextLine());

     Book book = bookService.getBook(bookId);

     if (book == null) {

         System.out.println("Book Not Found.");
         return;
     }

     if (book.getAvailableQuantity() <= 0) {

         System.out.println("Book is not available.");
         return;
     }

     bookIssueService.issueBook(loggedInStudent, book);

     FileHandler.saveBooks(bookService.getBooks());

     System.out.println("Book Issued Successfully.");

 }
 catch (NumberFormatException e) {

     System.out.println("Invalid Book ID.");

 }
 catch (Exception e) {

     System.out.println("Error : " + e.getMessage());
 }
}

//Return Book

public void returnBook() {

 if (loggedInStudent == null) {
     System.out.println("Please Login First.");
     return;
 }

 try {

     System.out.print("Enter Book ID : ");
     int bookId = Integer.parseInt(sc.nextLine());

     bookIssueService.returnBook(loggedInStudent.getStudentId(), bookId);

     FileHandler.saveBooks(bookService.getBooks());

     System.out.println("Book Returned Successfully.");

 } catch (NumberFormatException e) {

     System.out.println("Invalid Book ID.");

 } catch (Exception e) {

     System.out.println("Error : " + e.getMessage());
 }
}


//Renew Book

public void renewBook() {

 if (loggedInStudent == null) {
     System.out.println("Please Login First.");
     return;
 }

 try {

     System.out.print("Enter Book ID : ");
     int bookId = Integer.parseInt(sc.nextLine());

     bookIssueService.renewBook(loggedInStudent.getStudentId(), bookId);

     System.out.println("Book Renewed Successfully.");

 } catch (NumberFormatException e) {

     System.out.println("Invalid Book ID.");

 } catch (Exception e) {

     System.out.println("Error : " + e.getMessage());
 }
}


//Display Borrowed Books

public void viewBorrowedBooks() {

 if (loggedInStudent == null) {

     System.out.println("Please Login First.");
     return;
 }

 bookIssueService.displayStudentBooks(loggedInStudent.getStudentId());
}


//Logout

public void logout() {

 loggedInStudent = null;

 System.out.println("Logout Successfully.");
}


//Get Logged In Student

public Student getLoggedInStudent() {

 return loggedInStudent;
}


//Get All Students

public HashMap<String, Student> getStudents() {

 return students;
}


//Total Students

public int totalStudents() {

 return students.size();
}
 
 
    
    
    
    
    
    
    
    
    
    
    

}