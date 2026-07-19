package model;

import java.io.Serializable;

public class Librarian implements Serializable {

    private static final long serialVersionUID = 1L;

    private String librarianId;
    private String name;
    private String email;
    private String password;

    // Default Constructor
    public Librarian() {

    }

    // Parameterized Constructor
    public Librarian(String librarianId, String name,
                     String email, String password) {

        this.librarianId = librarianId;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Getters

    public String getLibrarianId() {
        return librarianId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    // Setters

    public void setLibrarianId(String librarianId) {
        this.librarianId = librarianId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Login Validation

    public boolean login(String email, String password) {

        return this.email.equals(email)
                && this.password.equals(password);
    }

    // Display Profile

    public void displayProfile() {

        System.out.println("\n========== LIBRARIAN PROFILE ==========");

        System.out.println("Librarian ID : " + librarianId);
        System.out.println("Name         : " + name);
        System.out.println("Email        : " + email);

        System.out.println("=======================================");
    }

    @Override
    public String toString() {

        return "\n=====================================\n"
                + "Librarian ID : " + librarianId + "\n"
                + "Name         : " + name + "\n"
                + "Email        : " + email + "\n"
                + "Password     : " + password + "\n"
                + "=====================================";
    }

}