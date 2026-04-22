package service;

import interfaces.Manageable;
import dao.DatabaseConnection;
import exception.BookNotAvailableException;
import exception.MemberNotFoundException;

import java.sql.*;
import java.util.Scanner;

public class LoanService implements Manageable {
    private Scanner scanner = new Scanner(System.in);
    private MemberService memberService = new MemberService();

    public void add() {
        issueLoan();
    }

    public void view() {
        try {
            String sql = "SELECT * FROM loans";
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n===== LOAN LIST =====");
            while (rs.next()) {
                System.out.println("Loan ID: " + rs.getInt("loan_id"));
                System.out.println("Member ID: " + rs.getInt("member_id"));
                System.out.println("Book ID: " + rs.getInt("book_id"));
                System.out.println("Loan Date: " + rs.getDate("loan_date"));
                System.out.println("Return Date: " + rs.getDate("return_date"));
                System.out.println("----------------------------");
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Error viewing loans: " + e.getMessage());
        }
    }

    public void update() {
        returnBook();
    }

    public void delete() {
        try {
            System.out.print("Enter loan ID to delete: ");
            int loanId = Integer.parseInt(scanner.nextLine());

            String sql = "DELETE FROM loans WHERE loan_id = ?";
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, loanId);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Loan deleted successfully.");
            } else {
                System.out.println("Loan ID not found.");
            }

            stmt.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Error deleting loan: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number input.");
        }
    }

    public void issueLoan() {
        try {
            System.out.print("Enter member ID: ");
            int memberId = Integer.parseInt(scanner.nextLine());

            if (!memberService.memberExists(memberId)) {
                throw new MemberNotFoundException("Member ID not found.");
            }

            System.out.print("Enter book ID: ");
            int bookId = Integer.parseInt(scanner.nextLine());

            if (!isBookAvailable(bookId)) {
                throw new BookNotAvailableException("Book is not available.");
            }

            String loanSql = "INSERT INTO loans (member_id, book_id, loan_date) VALUES (?, ?, CURDATE())";
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement loanStmt = conn.prepareStatement(loanSql);
            loanStmt.setInt(1, memberId);
            loanStmt.setInt(2, bookId);
            loanStmt.executeUpdate();

            String updateBookSql = "UPDATE books SET available = false WHERE book_id = ?";
            PreparedStatement bookStmt = conn.prepareStatement(updateBookSql);
            bookStmt.setInt(1, bookId);
            bookStmt.executeUpdate();

            System.out.println("Loan issued successfully.");

            loanStmt.close();
            bookStmt.close();
            conn.close();
        } catch (MemberNotFoundException | BookNotAvailableException e) {
            System.out.println(e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error issuing loan: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number input.");
        }
    }

    public void returnBook() {
        try {
            System.out.print("Enter loan ID: ");
            int loanId = Integer.parseInt(scanner.nextLine());

            int bookId = getBookIdByLoanId(loanId);
            if (bookId == -1) {
                System.out.println("Loan ID not found.");
                return;
            }

            Connection conn = DatabaseConnection.getConnection();

            String loanSql = "UPDATE loans SET return_date = CURDATE() WHERE loan_id = ? AND return_date IS NULL";
            PreparedStatement loanStmt = conn.prepareStatement(loanSql);
            loanStmt.setInt(1, loanId);
            int updated = loanStmt.executeUpdate();

            if (updated == 0) {
                System.out.println("Loan already returned or not found.");
                loanStmt.close();
                conn.close();
                return;
            }

            String bookSql = "UPDATE books SET available = true WHERE book_id = ?";
            PreparedStatement bookStmt = conn.prepareStatement(bookSql);
            bookStmt.setInt(1, bookId);
            bookStmt.executeUpdate();

            System.out.println("Book returned successfully.");

            loanStmt.close();
            bookStmt.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Error returning book: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number input.");
        }
    }

    private boolean isBookAvailable(int bookId) throws SQLException {
        String sql = "SELECT available FROM books WHERE book_id = ?";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, bookId);

        ResultSet rs = stmt.executeQuery();
        boolean available = false;

        if (rs.next()) {
            available = rs.getBoolean("available");
        }

        rs.close();
        stmt.close();
        conn.close();

        return available;
    }

    private int getBookIdByLoanId(int loanId) throws SQLException {
        String sql = "SELECT book_id FROM loans WHERE loan_id = ?";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, loanId);

        ResultSet rs = stmt.executeQuery();
        int bookId = -1;

        if (rs.next()) {
            bookId = rs.getInt("book_id");
        }

        rs.close();
        stmt.close();
        conn.close();

        return bookId;
    }
}