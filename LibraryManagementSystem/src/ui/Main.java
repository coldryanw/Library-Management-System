package ui;

import service.BookService;
import service.MemberService;
import service.LoanService;

import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static BookService bookService = new BookService();
    private static MemberService memberService = new MemberService();
    private static LoanService loanService = new LoanService();

    public static void main(String[] args) {
        int choice;

        do {
            showMainMenu();
            choice = readInt();

            switch (choice) {
                case 1:
                    manageBooks();
                    break;
                case 2:
                    manageMembers();
                    break;
                case 3:
                    manageLoans();
                    break;
                case 4:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);
    }

    private static void showMainMenu() {
        System.out.println("\n===== Library Management System =====");
        System.out.println("1. Manage Books");
        System.out.println("2. Manage Members");
        System.out.println("3. Manage Loans");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void manageBooks() {
        int choice;
        do {
            System.out.println("\n===== Book Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Back");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    bookService.add();
                    break;
                case 2:
                    bookService.view();
                    break;
                case 3:
                    bookService.update();
                    break;
                case 4:
                    bookService.delete();
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);
    }

    private static void manageMembers() {
        int choice;
        do {
            System.out.println("\n===== Member Menu =====");
            System.out.println("1. Add Member");
            System.out.println("2. View All Members");
            System.out.println("3. Update Member");
            System.out.println("4. Delete Member");
            System.out.println("5. Back");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    memberService.add();
                    break;
                case 2:
                    memberService.view();
                    break;
                case 3:
                    memberService.update();
                    break;
                case 4:
                    memberService.delete();
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);
    }

    private static void manageLoans() {
        int choice;
        do {
            System.out.println("\n===== Loan Menu =====");
            System.out.println("1. Issue Book");
            System.out.println("2. Return Book");
            System.out.println("3. View All Loans");
            System.out.println("4. Delete Loan");
            System.out.println("5. Back");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    loanService.add();
                    break;
                case 2:
                    loanService.update();
                    break;
                case 3:
                    loanService.view();
                    break;
                case 4:
                    loanService.delete();
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);
    }

    private static int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}