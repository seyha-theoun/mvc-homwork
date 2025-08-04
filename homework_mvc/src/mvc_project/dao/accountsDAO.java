package mvc_project.dao;

import mvc_project.model.accounts;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class accountsDAO {

    private Connection conn;

    public accountsDAO(Connection conn) {
        this.conn = conn;
    }

    public void addAccount(accounts account) throws SQLException {
        String sql = "INSERT INTO accounts (act_number, act_name, act_no, balance, over_limit, is_deleted, is_hide, cust_id, account_type) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, account.getActNumber());
            stmt.setString(2, account.getActName());
            stmt.setString(3, account.getActNo());
            stmt.setDouble(4, account.getBalance());
            stmt.setDouble(5, account.getOverLimit());
            stmt.setBoolean(6, account.isDeleted());
            stmt.setBoolean(7, account.isHide());
            stmt.setInt(8, account.getCustId());
            if (account.getAccountType() != null) {
                stmt.setInt(9, account.getAccountType());
            } else {
                stmt.setNull(9, java.sql.Types.INTEGER);
            }
            stmt.executeUpdate();
        }
    }

    public accounts getAccountById(int id) throws SQLException {
        String sql = "SELECT * FROM accounts WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToAccount(rs);
                }
            }
        }
        return null;
    }

    public List<accounts> getAllAccounts() throws SQLException {
        List<accounts> list = new ArrayList<>();
        String sql = "SELECT * FROM accounts";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapResultSetToAccount(rs));
            }
        }
        return list;
    }

    public void updateAccount(accounts account) throws SQLException {
        String sql = "UPDATE accounts SET act_number=?, act_name=?, act_no=?, balance=?, over_limit=?, is_deleted=?, is_hide=?, cust_id=?, account_type=? WHERE id=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, account.getActNumber());
            stmt.setString(2, account.getActName());
            stmt.setString(3, account.getActNo());
            stmt.setDouble(4, account.getBalance());
            stmt.setDouble(5, account.getOverLimit());
            stmt.setBoolean(6, account.isDeleted());
            stmt.setBoolean(7, account.isHide());
            stmt.setInt(8, account.getCustId());
            if (account.getAccountType() != null) {
                stmt.setInt(9, account.getAccountType());
            } else {
                stmt.setNull(9, Types.INTEGER);
            }
            stmt.setInt(10, account.getId());
            stmt.executeUpdate();
        }
    }

    public void deleteAccount(int id) throws SQLException {
        String sql = "DELETE FROM accounts WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    private accounts mapResultSetToAccount(ResultSet rs) throws SQLException {
        return new accounts(
                rs.getInt("id"),
                rs.getString("act_number"),
                rs.getString("act_name"),
                rs.getString("act_no"),
                rs.getDouble("balance"),
                rs.getDouble("over_limit"),
                rs.getBoolean("is_deleted"),
                rs.getBoolean("is_hide"),
                rs.getInt("cust_id"),
                rs.getObject("account_type") != null ? rs.getInt("account_type") : null
        );
    }
}
