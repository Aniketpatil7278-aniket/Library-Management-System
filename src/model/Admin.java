package model;

import java.io.Serializable;

public class Admin implements Serializable {

    private static final long serialVersionUID = 1L;

    private String username;
    private String password;

    // Default Constructor
    public Admin() {

    }

    // Parameterized Constructor
    public Admin(String username, String password) {

        this.username = username;
        this.password = password;
    }

    // Getters

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    // Setters

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Login Method

    public boolean login(String username, String password) {

        return this.username.equals(username)
                && this.password.equals(password);
    }

    // Display Admin Details

    public void displayAdmin() {

        System.out.println("\n========== ADMIN DETAILS ==========");
        System.out.println("Username : " + username);
        System.out.println("===================================");
    }

    @Override
    public String toString() {

        return "\n========== ADMIN ==========\n"
                + "Username : " + username + "\n"
                + "===========================";
    }

}