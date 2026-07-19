package model;

import java.io.Serializable;

public class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    private String studentId;
    private String name;
    private String department;
    private int year;
    private String email;
    private String password;
    private String securityQuestion;
    private String securityAnswer;

    // Default Constructor
    public Student() {

    }

    // Parameterized Constructor
    public Student(String studentId,
                   String name,
                   String department,
                   int year,
                   String email,
                   String password,
                   String securityQuestion,
                   String securityAnswer) {

        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.year = year;
        this.email = email;
        this.password = password;
        this.securityQuestion = securityQuestion;
        this.securityAnswer = securityAnswer;
    }

    // Getters

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getYear() {
        return year;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getSecurityQuestion() {
        return securityQuestion;
    }

    public String getSecurityAnswer() {
        return securityAnswer;
    }

    // Setters

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setSecurityQuestion(String securityQuestion) {
        this.securityQuestion = securityQuestion;
    }

    public void setSecurityAnswer(String securityAnswer) {
        this.securityAnswer = securityAnswer;
    }

    // Display Student Profile

    public void displayProfile() {

        System.out.println("\n========== STUDENT PROFILE ==========");

        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + name);
        System.out.println("Department : " + department);
        System.out.println("Year       : " + year);
        System.out.println("Email      : " + email);

        System.out.println("=====================================");
    }

    @Override
    public String toString() {

        return "\n=========================================\n"
                + "Student ID        : " + studentId + "\n"
                + "Name              : " + name + "\n"
                + "Department        : " + department + "\n"
                + "Year              : " + year + "\n"
                + "Email             : " + email + "\n"
                + "Password          : " + password + "\n"
                + "Security Question : " + securityQuestion + "\n"
                + "Security Answer   : " + securityAnswer + "\n"
                + "=========================================";
    }
}