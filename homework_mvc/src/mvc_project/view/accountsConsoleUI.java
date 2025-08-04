package mvc_project.view;

import mvc_project.dao.accountsDAO;
import mvc_project.model.accounts;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class accountsConsoleUI {

    private accountsDAO dao;
    private Scanner scanner;

    public accountsConsoleUI(Connection conn) {
        this.dao = new accountsDAO(conn);
        this.scanner = new Scanner(System.in);
    }

    public accountsConsoleUI() {
        try {
            Connection conn = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/postgres", "postgres", "1234");
            this.dao = new accountsDAO(conn);
        } catch (SQLException e) {
            System.out.println("❌ Database connection error: " + e.getMessage());
            this.dao = null;
        }
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        if (dao == null) {
            System.out.println("Cannot start application without a database connection.");
            return;
        }

        while (true) {
            System.out.println("\n--- 📘 Accounts Menu ---");
            System.out.println("1. ➕ Add Account");
            System.out.println("2. 📋 List All Accounts");
            System.out.println("3. ❌ Exit");
            System.out.print("Choose option: ");

            int option;
            try {
                option = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Invalid input. Please enter a number.");
                continue;
            }

            try {
                switch (option) {
                    case 1 -> addAccount();
                    case 2 -> listAccounts();
                    case 3 -> {
                        System.out.println("👋 Goodbye!");
                        scanner.close();
                        return;
                    }
                    default -> System.out.println("⚠️ Invalid option. Try again.");
                }
            } catch (SQLException e) {
                System.out.println("❌ Database error: " + e.getMessage());
            }
        }
    }

    private void addAccount() throws SQLException {
        try {
            System.out.print("Account Number: ");
            String actNumber = scanner.nextLine().trim();

            System.out.print("Account Name: ");
            String actName = scanner.nextLine().trim();

            System.out.print("Account No: ");
            String actNo = scanner.nextLine().trim();

            if (actNumber.isEmpty() || actName.isEmpty() || actNo.isEmpty()) {
                System.out.println("⚠️ Account Number, Name, and No cannot be empty.");
                return;
            }

            System.out.print("Balance: ");
            double balance = Double.parseDouble(scanner.nextLine());

            System.out.print("Over Limit: ");
            double overLimit = Double.parseDouble(scanner.nextLine());

            System.out.print("Is Deleted (true/false): ");
            boolean isDeleted = Boolean.parseBoolean(scanner.nextLine());

            System.out.print("Is Hide (true/false): ");
            boolean isHide = Boolean.parseBoolean(scanner.nextLine());

            System.out.print("Customer ID: ");
            int custId = Integer.parseInt(scanner.nextLine());

            System.out.print("Account Type (enter 0 if none): ");
            int accountTypeInput = Integer.parseInt(scanner.nextLine());
            Integer accountType = (accountTypeInput == 0) ? null : accountTypeInput;

            accounts account = new accounts(
                    0,
                    actNumber,
                    actName,
                    actNo,
                    balance,
                    overLimit,
                    isDeleted,
                    isHide,
                    custId,
                    accountType
            );

            dao.addAccount(account);
            System.out.println("✅ Account added successfully!");

        } catch (InputMismatchException | NumberFormatException e) {
            System.out.println("⚠️ Invalid input format. Please enter correct data types.");
        }
    }

    private void listAccounts() throws SQLException {
        List<accounts> accountsList = dao.getAllAccounts();
        if (accountsList == null || accountsList.isEmpty()) {
            System.out.println("ℹ️ No accounts found.");
            return;
        }

        System.out.println("\n--- 🧾 Accounts List ---");
        for (accounts acc : accountsList) {
            System.out.printf("ID: %d | Name: %s | Number: %s | Balance: %.2f | Deleted: %b%n",
                    acc.getId(), acc.getActName(), acc.getActNumber(), acc.getBalance(), acc.isDeleted());
        }
    }
}
