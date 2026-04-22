package service;

import interfaces.Manageable;
import dao.DatabaseConnection;
import exception.MemberNotFoundException;

import java.sql.*;
import java.util.Scanner;

public class MemberService implements Manageable {
    private Scanner scanner = new Scanner(System.in);

    public void add() {
        try {
            System.out.print("Enter member name: ");
            String name = scanner.nextLine();

            System.out.print("Enter member email: ");
            String email = scanner.nextLine();

            System.out.print("Enter membership date (YYYY-MM-DD): ");
            String membershipDate = scanner.nextLine();

            System.out.print("Is member active? (true/false): ");
            boolean active = Boolean.parseBoolean(scanner.nextLine());

            String sql = "INSERT INTO members (name, email, membership_date, active) VALUES (?, ?, ?, ?)";
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setDate(3, Date.valueOf(membershipDate));
            stmt.setBoolean(4, active);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Member added successfully.");
            }

            stmt.close();
            conn.close();
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid date format. Use YYYY-MM-DD.");
        } catch (SQLException e) {
            System.out.println("Error adding member: " + e.getMessage());
        }
    }

    public void view() {
        try {
            String sql = "SELECT * FROM members";
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n===== MEMBER LIST =====");
            while (rs.next()) {
                System.out.println("Member ID: " + rs.getInt("member_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Membership Date: " + rs.getDate("membership_date"));
                System.out.println("Active: " + rs.getBoolean("active"));
                System.out.println("----------------------------");
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Error viewing members: " + e.getMessage());
        }
    }

    public void update() {
        try {
            System.out.print("Enter member ID to update: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter new name: ");
            String name = scanner.nextLine();

            System.out.print("Enter new email: ");
            String email = scanner.nextLine();

            System.out.print("Enter new membership date (YYYY-MM-DD): ");
            String membershipDate = scanner.nextLine();

            System.out.print("Is member active? (true/false): ");
            boolean active = Boolean.parseBoolean(scanner.nextLine());

            String sql = "UPDATE members SET name = ?, email = ?, membership_date = ?, active = ? WHERE member_id = ?";
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setDate(3, Date.valueOf(membershipDate));
            stmt.setBoolean(4, active);
            stmt.setInt(5, id);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Member updated successfully.");
            } else {
                throw new MemberNotFoundException("Member ID not found.");
            }

            stmt.close();
            conn.close();
        } catch (MemberNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid date format. Use YYYY-MM-DD.");
        } catch (SQLException e) {
            System.out.println("Error updating member: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number input.");
        }
    }

    public void delete() {
        try {
            System.out.print("Enter member ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine());

            String sql = "DELETE FROM members WHERE member_id = ?";
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Member deleted successfully.");
            } else {
                throw new MemberNotFoundException("Member ID not found.");
            }

            stmt.close();
            conn.close();
        } catch (MemberNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error deleting member: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number input.");
        }
    }

    public boolean memberExists(int memberId) throws SQLException {
        String sql = "SELECT * FROM members WHERE member_id = ?";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, memberId);

        ResultSet rs = stmt.executeQuery();
        boolean exists = rs.next();

        rs.close();
        stmt.close();
        conn.close();

        return exists;
    }
}