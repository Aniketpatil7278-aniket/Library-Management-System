package util;

import java.util.regex.Pattern;

public class Validation {

    // Student ID (Example: S101)
    public static boolean isValidStudentId(String studentId) {

        return Pattern.matches("S\\d{3}", studentId);
    }

    // Book ID (>0)
    public static boolean isValidBookId(int bookId) {

        return bookId > 0;
    }

    // Name (Only letters and spaces)
    public static boolean isValidName(String name) {

        return Pattern.matches("[A-Za-z ]{3,50}", name);
    }

    // Email
    public static boolean isValidEmail(String email) {

        return Pattern.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$",
                email);
    }

//password
    public static boolean isValidPassword(String password) {

        return Pattern.matches(
                "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)"
                + "(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
                password);
    }

    // Quantity

    public static boolean isValidQuantity(int quantity) {

        return quantity >= 0;
    }

    // Year (1 to 5)

    public static boolean isValidYear(int year) {

        return year >= 1 && year <= 5;
    }

    // Book Title

    public static boolean isValidBookTitle(String title) {

        return title != null &&
               !title.trim().isEmpty();
    }

    // Author Name

    public static boolean isValidAuthor(String author) {

        return author != null &&
               !author.trim().isEmpty();
    }

    // Publisher

    public static boolean isValidPublisher(String publisher) {

        return publisher != null &&
               !publisher.trim().isEmpty();
    }

    // Category

    public static boolean isValidCategory(String category) {

        return category != null &&
               !category.trim().isEmpty();
    }

}