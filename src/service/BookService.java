package service;

import java.util.ArrayList;
import java.util.Scanner;

import file.FileHandler;
import model.Book;

public class BookService {

    private Scanner sc = new Scanner(System.in);

    // Store all books
    private ArrayList<Book> books = FileHandler.loadBooks();

    // Constructor
    public BookService() {

        if (books == null) {
            books = new ArrayList<>();
        }
    }

    //_________________________ Add Book_______________________
    public void addBook() {

        System.out.println("\n========== ADD BOOK ==========");

        try {

            System.out.print("Enter Book ID : ");
            int bookId = Integer.parseInt(sc.nextLine());

            // Check Duplicate Book ID
            for (Book book : books) {

                if (book.getBookId() == bookId) {

                    System.out.println("Book ID already exists.");
                    return;
                }
            }

            System.out.print("Enter Book Title : ");
            String title = sc.nextLine();

            System.out.print("Enter Author Name : ");
            String author = sc.nextLine();

            System.out.print("Enter Publisher : ");
            String publisher = sc.nextLine();

            System.out.print("Enter Category : ");
            String category = sc.nextLine();

            System.out.print("Enter Quantity : ");
            int quantity = Integer.parseInt(sc.nextLine());

            if (quantity <= 0) {

                System.out.println("Quantity must be greater than 0.");
                return;
            }

            Book book = new Book(
                    bookId,
                    title,
                    author,
                    publisher,
                    category,
                    quantity,
                    quantity
            );

            books.add(book);

            // Save to books.txt
            FileHandler.saveBooks(books);

            System.out.println("\nBook Added Successfully.");

        }
        catch (NumberFormatException e) {

            System.out.println("Invalid numeric input.");

        }
        catch (Exception e) {

            System.out.println("Error : " + e.getMessage());
        }
    }
    
 //_____________________ Update Book__________________

 public void updateBook() {

     System.out.println("\n========== UPDATE BOOK ==========");

     try {

         System.out.print("Enter Book ID : ");
         int bookId = Integer.parseInt(sc.nextLine());

         Book book = null;

         for (Book b : books) {

             if (b.getBookId() == bookId) {
                 book = b;
                 break;
             }
         }

         if (book == null) {

             System.out.println("Book Not Found.");
             return;
         }

         System.out.print("Enter New Title : ");
         book.setTitle(sc.nextLine());

         System.out.print("Enter New Author : ");
         book.setAuthor(sc.nextLine());

         System.out.print("Enter New Publisher : ");
         book.setPublisher(sc.nextLine());

         System.out.print("Enter New Category : ");
         book.setCategory(sc.nextLine());

         System.out.print("Enter New Quantity : ");
         int quantity = Integer.parseInt(sc.nextLine());

         if (quantity <= 0) {

             System.out.println("Quantity must be greater than zero.");
             return;
         }

         int issuedBooks = book.getQuantity() - book.getAvailableQuantity();

         book.setQuantity(quantity);

         if (quantity >= issuedBooks) {

             book.setAvailableQuantity(quantity - issuedBooks);

         } else {

             System.out.println("Cannot reduce quantity below issued books.");
             return;
         }

         FileHandler.saveBooks(books);

         System.out.println("Book Updated Successfully.");

     }
     catch (NumberFormatException e) {

         System.out.println("Invalid Number.");

     }
     catch (Exception e) {

         System.out.println("Error : " + e.getMessage());
     }
 }


 // _____________________Delete Book_________________
 public void deleteBook() {

     System.out.println("\n========== DELETE BOOK ==========");

     try {

         System.out.print("Enter Book ID : ");
         int bookId = Integer.parseInt(sc.nextLine());

         Book removeBook = null;

         for (Book book : books) {

             if (book.getBookId() == bookId) {

                 removeBook = book;
                 break;
             }
         }

         if (removeBook == null) {

             System.out.println("Book Not Found.");
             return;
         }

         books.remove(removeBook);

         FileHandler.saveBooks(books);

         System.out.println("Book Deleted Successfully.");

     }
     catch (NumberFormatException e) {

         System.out.println("Invalid Book ID.");

     }
     catch (Exception e) {

         System.out.println("Error : " + e.getMessage());
     }
 }


 // __________________Search Book By ID__________________

 public void searchBook() {

     System.out.println("\n========== SEARCH BOOK ==========");

     try {

         System.out.print("Enter Book ID : ");
         int bookId = Integer.parseInt(sc.nextLine());

         for (Book book : books) {

             if (book.getBookId() == bookId) {

                 System.out.println(book);
                 return;
             }
         }

         System.out.println("Book Not Found.");

     }
     catch (NumberFormatException e) {

         System.out.println("Invalid Book ID.");

     }
     catch (Exception e) {

         System.out.println("Error : " + e.getMessage());
     }
 }
 
//________________________View All Books_____________________

public void viewAllBooks() {

  System.out.println("\n========== ALL BOOKS ==========");

  if (books.isEmpty()) {
      System.out.println("No Books Available.");
      return;
  }

  for (Book book : books) {
      System.out.println(book);
  }
}


//____________________Search Book By Title____________________

public void searchBookByTitle() {

  System.out.print("\nEnter Book Title : ");
  String title = sc.nextLine();

  boolean found = false;

  for (Book book : books) {

      if (book.getTitle().equalsIgnoreCase(title)) {

          System.out.println(book);
          found = true;
      }
  }

  if (!found) {
      System.out.println("Book Not Found.");
  }
}



//______________________Book Availability_________________________

public void bookAvailability() {

  System.out.print("\nEnter Book ID : ");

  try {

      int id = Integer.parseInt(sc.nextLine());

      for (Book book : books) {

          if (book.getBookId() == id) {

              System.out.println("\n========== BOOK AVAILABILITY ==========");
              System.out.println("Book Title : " + book.getTitle());
              System.out.println("Available  : " + book.getAvailableQuantity());
              System.out.println("Total      : " + book.getQuantity());

              if (book.getAvailableQuantity() > 0) {
                  System.out.println("Status     : Available");
              } else {
                  System.out.println("Status     : Not Available");
              }

              return;
          }
      }

      System.out.println("Book Not Found.");

  } catch (NumberFormatException e) {

      System.out.println("Invalid Book ID.");

  } catch (Exception e) {

      System.out.println("Error : " + e.getMessage());
  }
}


//___________________Get Book By ID___________________

public Book getBook(int bookId) {

  for (Book book : books) {

      if (book.getBookId() == bookId) {
          return book;
      }
  }

  return null;
}


//Get All Books

public ArrayList<Book> getBooks() {
  return books;
}


//Total Books

public int totalBooks() {
  return books.size();
}
 
 
 
 
 
 
 
 
 

}