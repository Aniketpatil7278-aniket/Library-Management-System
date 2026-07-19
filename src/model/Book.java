package model;

import java.io.Serializable;

public class Book implements Serializable {

    private static final long serialVersionUID = 1L;

    private int bookId;
    private String title;
    private String author;
    private String publisher;
    private String category;
    private int quantity;
    private int availableQuantity;

    // Default Constructor
    public Book() {

    }

    // Parameterized Constructor
    public Book(int bookId, String title, String author,
                String publisher, String category,
                int quantity, int availableQuantity) {

        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.category = category;
        this.quantity = quantity;
        this.availableQuantity = availableQuantity;
    }

    // Getters

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getPublisher() {
        return publisher;
    }

    public String getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    // Setters

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    // Issue Book
    public boolean issueBook() {

        if (availableQuantity > 0) {
            availableQuantity--;
            return true;
        }

        return false;
    }

    // Return Book
    public void returnBook() {

        if (availableQuantity < quantity) {
            availableQuantity++;
        }
    }

    // Display Book Details
    public void displayBook() {

        System.out.println("\n========== BOOK DETAILS ==========");

        System.out.println("Book ID            : " + bookId);
        System.out.println("Title              : " + title);
        System.out.println("Author             : " + author);
        System.out.println("Publisher          : " + publisher);
        System.out.println("Category           : " + category);
        System.out.println("Total Quantity     : " + quantity);
        System.out.println("Available Quantity : " + availableQuantity);

        System.out.println("==================================");
    }

    @Override
    public String toString() {

        return "\n=====================================\n"
                + "Book ID            : " + bookId + "\n"
                + "Title              : " + title + "\n"
                + "Author             : " + author + "\n"
                + "Publisher          : " + publisher + "\n"
                + "Category           : " + category + "\n"
                + "Total Quantity     : " + quantity + "\n"
                + "Available Quantity : " + availableQuantity + "\n"
                + "=====================================";
    }
}