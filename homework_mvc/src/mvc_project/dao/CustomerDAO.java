package mvc_project.dao;

import mvc_project.model.Customer;
import mvc_project.config.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class CustomerDAO {

    public List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM customers WHERE is_deleted = FALSE";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Customer customer = new Customer(
                        rs.getInt("id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("phone_number"),
                        rs.getBoolean("is_deleted"),
                        rs.getString("dob")
                );
                customers.add(customer);
            }
        } catch (SQLException e) {
            System.out.println("⚠️ Failed to retrieve customers: " + e.getMessage());
        }

        return customers;
    }



    public boolean addCustomer(Customer customer) {
        String sql = "INSERT INTO customers (full_name, email, phone_number, is_deleted, dob) VALUES (?, ?, ?, false, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, customer.getFullName());
            pstmt.setString(2, customer.getEmail());
            pstmt.setString(3, customer.getPhoneNumber());

            // Convert dob string (YYYY-MM-DD) to java.sql.Date
            try {
                LocalDate localDate = LocalDate.parse(customer.getDob());
                Date sqlDate = Date.valueOf(localDate);
                pstmt.setDate(4, sqlDate);
            } catch (DateTimeParseException e) {
                System.out.println("⚠️ Invalid DOB format, setting DOB to NULL.");
                pstmt.setDate(4, null);  // or handle error differently
            }

            pstmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("❌ Failed to add customer: " + e.getMessage());
            return false;
        }
    }


    public boolean deleteCustomerById(int id) {
        String sql = "UPDATE customers SET is_deleted = true WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int affected = pstmt.executeUpdate();
            return affected > 0;

        } catch (SQLException e) {
            System.out.println("❌ Failed to delete customer: " + e.getMessage());
            return false;
        }
    }

    public boolean updateCustomer(Customer customer) {
        String sql = "UPDATE customers SET full_name = ?, email = ?, phone_number = ? WHERE id = ? AND is_deleted = FALSE";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, customer.getFullName());
            pstmt.setString(2, customer.getEmail());
            pstmt.setString(3, customer.getPhoneNumber());
            pstmt.setInt(4, customer.getId());

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("❌ Failed to update customer: " + e.getMessage());
            return false;
        }
    }

    public Customer getCustomerById(int id) {
        String sql = "SELECT * FROM customers WHERE id = ? AND is_deleted = FALSE";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Customer(
                        rs.getInt("id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("phone_number"),
                        rs.getBoolean("is_deleted"),
                        rs.getString("dob")
                );
            }

        } catch (SQLException e) {
            System.out.println("❌ Error getting customer by ID: " + e.getMessage());
        }

        return null;
    }

    public List<Customer> searchCustomerByIdOrEmail(Integer id, String email) {
        List<Customer> customers = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM customers WHERE is_deleted = FALSE");

        boolean hasId = id != null && id > 0;
        boolean hasEmail = email != null && !email.trim().isEmpty();

        if (!hasId && !hasEmail) {
            return customers; // empty list if no search criteria
        }

        if (hasId) {
            sql.append(" AND id = ?");
        }
        if (hasEmail) {
            sql.append(hasId ? " AND" : " AND");
            sql.append(" email LIKE ?");
        }

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            int paramIndex = 1;
            if (hasId) {
                pstmt.setInt(paramIndex++, id);
            }
            if (hasEmail) {
                pstmt.setString(paramIndex++, "%" + email + "%"); // partial match with LIKE
            }

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Customer customer = new Customer(
                        rs.getInt("id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("phone_number"),
                        rs.getBoolean("is_deleted"),
                        rs.getString("dob")
                );
                customers.add(customer);
            }
        } catch (SQLException e) {
            System.out.println("❌ Failed to search customers: " + e.getMessage());
        }

        return customers;
    }
}
