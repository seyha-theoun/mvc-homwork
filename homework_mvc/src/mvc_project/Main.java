package mvc_project;

import mvc_project.view.CustomerConsoleUI;
import mvc_project.view.accountsConsoleUI;

import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Customer Menu");
            System.out.println("2. Accounts Menu");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> new CustomerConsoleUI().menu();
                case 2 -> new accountsConsoleUI().start();
                case 3 -> {
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;  // exit program
                }

                default -> System.out.println("Invalid option. Try again.");
            }
        }

//         String URL = "jdbc:postgresql://localhost:5432/postgres";
//         String USER = "postgres";
//         String PASSWORD = "1234";
//         String sql = "INSERT INTO customers (full_name,gender,dob,email,phone_number,address) VALUES (?,?,?,?,?,?)";
//         String select = "SELECT * FROM customers";

//         try(  Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)) {
//
//             System.out.println("Connected to the database successfully!");
//             PreparedStatement preparedStatement = connection.prepareStatement(sql);
//             preparedStatement.setString(1, "John Doe");
//                preparedStatement.setString(2,"Male");
//                preparedStatement.setDate(3, Date.valueOf("1990-01-01"));
//                preparedStatement.setString(4,"siem@gamil.com");
//                preparedStatement.setString(5,"1234567890");
//                preparedStatement.setString(6,"123 Main St, City, Country");
//
//
//                int rowUpdated = preparedStatement.executeUpdate();
//
//             System.out.println(rowUpdated);
//
//
//
//
//         } catch (SQLException e) {
//             System.err.println("Connection failed: " + e.getMessage());
//
//         }

//        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
//             PreparedStatement preparedStatement = connection.prepareStatement(select);
//             ResultSet resultSet = preparedStatement.executeQuery()) {
//
//            System.out.println(" Connected and selected data from the database successfully!");
//
//            // Process the result set
//            while (resultSet.next()) {
//                int id = resultSet.getInt("id");
//                String fullName = resultSet.getString("full_name");
//                String gender = resultSet.getString("gender");
//                String dob = resultSet.getString("dob");
//                String email = resultSet.getString("email");
//                String phoneNumber = resultSet.getString("phone_number");
//                String address = resultSet.getString("address");
//
//                System.out.println("ID: " + id);
//                System.out.println("Full Name: " + fullName);
//                System.out.println("Gender: " + gender);
//                System.out.println("Date of Birth: " + dob);
//
//                System.out.println("Email: " + email);
//                System.out.println("Phone Number: " + phoneNumber);
//                System.out.println("Address: " + address);
//                System.out.println("------------------------");
//            }
//
//        } catch (SQLException e) {
//            System.err.println(" Connection or query failed: " + e.getMessage());
//        }

    }
}
