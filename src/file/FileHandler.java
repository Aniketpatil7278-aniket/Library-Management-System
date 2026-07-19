package file;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

import model.Book;
import model.BookIssue;
import model.Student;

public class FileHandler {

    // ==========================
    // Data Folder
    // ==========================

    private static final String DATA_FOLDER = "data";

    private static final String BOOK_FILE =
            DATA_FOLDER + "/books.txt";

    private static final String STUDENT_FILE =
            DATA_FOLDER + "/students.txt";

    private static final String ISSUE_FILE =
            DATA_FOLDER + "/issuedBooks.txt";

    private static final String BORROWED_FILE =
            DATA_FOLDER + "/borrowedBooks.txt";

    // Automatically create folder & files
    static {
        createFiles();
    }

    // ==========================
    // Create Folder & Files
    // ==========================

    private static void createFiles() {

        try {

            File folder = new File(DATA_FOLDER);

            if (!folder.exists()) {
                folder.mkdir();
            }

            new File(BOOK_FILE).createNewFile();
            new File(STUDENT_FILE).createNewFile();
            new File(ISSUE_FILE).createNewFile();
            new File(BORROWED_FILE).createNewFile();

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    // ==================================================
    // SAVE BOOKS
    // ==================================================

    public static void saveBooks(ArrayList<Book> books) {

        try (BufferedWriter bw =
                new BufferedWriter(new FileWriter(BOOK_FILE))) {

            for (Book book : books) {

                bw.write(
                        book.getBookId() + "," +
                        book.getTitle() + "," +
                        book.getAuthor() + "," +
                        book.getCategory() + "," +
                        book.getQuantity() + "," +
                        book.getAvailableQuantity()
                );

                bw.newLine();
            }

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    // ==================================================
    // LOAD BOOKS
    // ==================================================

    public static ArrayList<Book> loadBooks() {

        ArrayList<Book> books = new ArrayList<>();

        try (BufferedReader br =
                new BufferedReader(new FileReader(BOOK_FILE))) {

            String line;

            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");

                Book book = new Book(
                        Integer.parseInt(data[0]),   
                        data[1],                     
                        data[2],                     
                        data[3],                     
                        data[4],                     
                        Integer.parseInt(data[5]),   
                        Integer.parseInt(data[6])    
                );

                books.add(book);

                book.setAvailableQuantity(
                        Integer.parseInt(data[5])
                );

                books.add(book);
            }

        } catch (IOException e) {

            e.printStackTrace();
        }

        return books;
 }
    
 // ==================================================
 // SAVE STUDENTS
 // ==================================================

 public static void saveStudents(HashMap<String, Student> students) {

     try (BufferedWriter bw =
             new BufferedWriter(new FileWriter(STUDENT_FILE))) {

         for (Student student : students.values()) {

             bw.write(
                     student.getStudentId() + "," +
                     student.getName() + "," +
                     student.getDepartment() + "," +
                     student.getYear() + "," +
                     student.getEmail() + "," +
                     student.getPassword()
             );

             bw.newLine();
         }

     } catch (IOException e) {

         e.printStackTrace();
     }
 }


 // ==================================================
 // LOAD STUDENTS
 // ==================================================

public static HashMap<String, Student> loadStudents() {

  HashMap<String, Student> students = new HashMap<>();

  try (BufferedReader br =
          new BufferedReader(new FileReader(STUDENT_FILE))) {

      String line;

      while ((line = br.readLine()) != null) {

          if (line.trim().isEmpty()) {
              continue;
          }

          String[] data = line.split(",");

          Student student = new Student(
                  data[0],                      // Student ID
                  data[1],                      // Name
                  data[2],                      // Department
                  Integer.parseInt(data[3]),    // Year
                  data[4],                      // Email
                  data[5],                      // Password
                  data[6],                      // Security Question
                  data[7]                       // Security Answer
          );

          students.put(student.getStudentId(), student);
      }

  } catch (IOException e) {
      e.printStackTrace();
  }

  return students;
}

//==================================================
//SAVE ISSUED BOOKS
//==================================================

public static void saveIssuedBooks(HashMap<Integer, BookIssue> issuedBooks) {

 try (BufferedWriter bw =
         new BufferedWriter(new FileWriter(ISSUE_FILE))) {

     for (BookIssue issue : issuedBooks.values()) {

         bw.write(
                 issue.getIssueId() + "," +
                 issue.getStudentId() + "," +
                 issue.getBookId() + "," +
                 issue.getIssueDate() + "," +
                 issue.getDueDate() + "," +
                 issue.getReturnDate() + "," +
                 issue.getFine() + "," +
                 issue.isReturned()
         );

         bw.newLine();
     }

 } catch (IOException e) {
     e.printStackTrace();
 }
}

//==================================================
//LOAD ISSUED BOOKS

public static HashMap<Integer, BookIssue> loadIssuedBooks() {

 HashMap<Integer, BookIssue> issuedBooks = new HashMap<>();

 try (BufferedReader br =
         new BufferedReader(new FileReader(ISSUE_FILE))) {

     String line;

     while ((line = br.readLine()) != null) {

         if (line.trim().isEmpty()) {
             continue;
         }

         String[] data = line.split(",");

         LocalDate returnDate = null;

         if (!data[5].equals("null")) {
             returnDate = LocalDate.parse(data[5]);
         }

         BookIssue issue = new BookIssue(

                 Integer.parseInt(data[0]),      
                 data[1],                        
                 Integer.parseInt(data[2]),      
                 LocalDate.parse(data[3]),       
                 LocalDate.parse(data[4]),       
                 returnDate,                                             
                 Double.parseDouble(data[6]),     
                 Boolean.parseBoolean(data[7])  
         );

         issuedBooks.put(issue.getIssueId(), issue);
     }

 } catch (IOException e) {
     e.printStackTrace();
 }

 return issuedBooks;
}

//==================================================
//SAVE BORROWED BOOKS
//==================================================

public static void saveBorrowedBooks(
     HashMap<String, ArrayList<Book>> borrowedBooks) {

 try (BufferedWriter bw =
         new BufferedWriter(new FileWriter(BORROWED_FILE))) {

     for (String studentId : borrowedBooks.keySet()) {

         ArrayList<Book> books = borrowedBooks.get(studentId);

         for (Book book : books) {

             bw.write(
                     studentId + "," +
                     book.getBookId() + "," +
                     book.getTitle() + "," +
                     book.getAuthor() + "," +
                     book.getPublisher() + "," +
                     book.getCategory() + "," +
                     book.getQuantity() + "," +
                     book.getAvailableQuantity()
             );

             bw.newLine();
         }
     }

 } catch (IOException e) {

     e.printStackTrace();
 }
}

//==================================================
//LOAD BORROWED BOOKS
//==================================================

public static HashMap<String, ArrayList<Book>> loadBorrowedBooks() {

 HashMap<String, ArrayList<Book>> borrowedBooks = new HashMap<>();

 try (BufferedReader br =
         new BufferedReader(new FileReader(BORROWED_FILE))) {

     String line;

     while ((line = br.readLine()) != null) {

         if (line.trim().isEmpty()) {
             continue;
         }

         String[] data = line.split(",");

         String studentId = data[0];

         Book book = new Book(

                 Integer.parseInt(data[1]), // Book ID
                 data[2],                   // Title
                 data[3],                   // Author
                 data[4],                   // Publisher
                 data[5],                   // Category
                 Integer.parseInt(data[6]), // Quantity
                 Integer.parseInt(data[7])  // Available Quantity
         );

         if (!borrowedBooks.containsKey(studentId)) {

             borrowedBooks.put(studentId, new ArrayList<>());
         }

         borrowedBooks.get(studentId).add(book);
     }

 } catch (IOException e) {

     e.printStackTrace();
 }

 return borrowedBooks;
}

//CLEAR ALL DATA FILES

public static void clearAllFiles() {

 try {

     new FileWriter(BOOK_FILE).close();
     new FileWriter(STUDENT_FILE).close();
     new FileWriter(ISSUE_FILE).close();
     new FileWriter(BORROWED_FILE).close();

     System.out.println("All data files cleared successfully.");

 } catch (IOException e) {

     e.printStackTrace();
 }
}



    
    
    
    
    
    
}