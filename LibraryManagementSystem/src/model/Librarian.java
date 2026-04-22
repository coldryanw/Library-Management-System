package model;

public class Librarian extends Person {
    private String employeeNumber;

    public Librarian() {
    }

    public Librarian(int librarianId, String name, String email, String employeeNumber) {
        super(librarianId, name, email);
        this.employeeNumber = employeeNumber;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    public void addBook() {
        System.out.println(name + " added a book.");
    }

    public void removeBook() {
        System.out.println(name + " removed a book.");
    }

    @Override
    public void displayInfo() {
        System.out.println("Librarian ID: " + personId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Employee Number: " + employeeNumber);
    }
}