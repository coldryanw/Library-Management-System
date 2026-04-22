package service;

import interfaces.Manageable;
import dao.DatabaseConnection;

import java.sql.*;
import java.util.Scanner;;

public class BookService implements Manageable {
    private Scanner scanner = new Scanner(System.in);
    public void add() {
        try {
            System.out.print("Enter book title: ");
            String title = scanner.nextLine();

            System.out.print("Enter author: ");
            String author = scanner.nextLine();

            System.out.print("Enter ISBN: ");
            String isbn = scanner.nextLine();

            String sql = "INSERT INTO books (title, author, isbn, available) VALUES (?, ?, ?, ?)";
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, title);
            stmt.setString(2, author);
            stmt.setString(3, isbn);
            stmt.setBoolean(4, true);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Book added successfully.");
            }

            stmt.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Error adding book: " + e.getMessage());
        }
    }
    public void view() {
        try {
            String sql = "SELECT * FROM books";
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n===== BOOK LIST =====");
            while (rs.next()) {
                System.out.println("Book ID: " + rs.getInt("book_id"));
                System.out.println("Title: " + rs.getString("title"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("ISBN: " + rs.getString("isbn"));
                System.out.println("Available: " + rs.getBoolean("available"));
                System.out.println("----------------------------");
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Error viewing books: " + e.getMessage());
        }
    }

    public void update() {
        try {
            System.out.print("Enter book ID to update: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter new title: ");
            String title = scanner.nextLine();

            System.out.print("Enter new author: ");
            String author = scanner.nextLine();

            System.out.print("Enter new ISBN: ");
            String isbn = scanner.nextLine();

            System.out.print("Is the book available? (true/false): ");
            boolean available = Boolean.parseBoolean(scanner.nextLine());

            String sql = "UPDATE books SET title = ?, author = ?, isbn = ?, available = ? WHERE book_id = ?";
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, title);
            stmt.setString(2, author);
            stmt.setString(3, isbn);
            stmt.setBoolean(4, available);
            stmt.setInt(5, id);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Book updated successfully.");
            } else {
                System.out.println("Book ID not found.");
            }

            stmt.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Error updating book: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number input.");
        }
    }

    public void delete() {
        try {
            System.out.print("Enter book ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine());

            String sql = "DELETE FROM books WHERE book_id = ?";
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Book deleted successfully.");
            } else {
                System.out.println("Book ID not found.");
            }

            stmt.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Error deleting book: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number input.");
        }
    }
}