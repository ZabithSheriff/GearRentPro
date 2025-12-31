package dao;

import entity.Customer;
import util.DBConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    public Customer findById(int customerId) throws SQLException {
        String sql = "SELECT c.*, ml.level_name as membership_level_name " +
                    "FROM customer c " +
                    "JOIN membership_level ml ON c.membership_level_id = ml.level_id " +
                    "WHERE c.customer_id = ?";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, customerId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractCustomerFromResultSet(rs);
                }
            }
        }
        return null;
    }

    public Customer findByCode(String customerCode) throws SQLException {
        String sql = "SELECT c.*, ml.level_name as membership_level_name " +
                    "FROM customer c " +
                    "JOIN membership_level ml ON c.membership_level_id = ml.level_id " +
                    "WHERE c.customer_code = ?";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, customerCode);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractCustomerFromResultSet(rs);
                }
            }
        }
        return null;
    }

    public List<Customer> findAll() throws SQLException {
        String sql = "SELECT c.*, ml.level_name as membership_level_name " +
                    "FROM customer c " +
                    "JOIN membership_level ml ON c.membership_level_id = ml.level_id " +
                    "WHERE c.is_active = TRUE " +
                    "ORDER BY c.full_name";
        List<Customer> customers = new ArrayList<>();
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                customers.add(extractCustomerFromResultSet(rs));
            }
        }
        return customers;
    }

    public List<Customer> search(String keyword) throws SQLException {
        String sql = "SELECT c.*, ml.level_name as membership_level_name " +
                    "FROM customer c " +
                    "JOIN membership_level ml ON c.membership_level_id = ml.level_id " +
                    "WHERE c.is_active = TRUE " +
                    "AND (c.full_name LIKE ? OR c.customer_code LIKE ? OR c.nic_passport LIKE ? " +
                    "OR c.contact_no LIKE ? OR c.email LIKE ?) " +
                    "ORDER BY c.full_name";
        List<Customer> customers = new ArrayList<>();
        String searchPattern = "%" + keyword + "%";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            for (int i = 1; i <= 5; i++) {
                pstmt.setString(i, searchPattern);
            }
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    customers.add(extractCustomerFromResultSet(rs));
                }
            }
        }
        return customers;
    }

    public void save(Customer customer) throws SQLException {
        String sql = "INSERT INTO customer (customer_code, full_name, nic_passport, contact_no, " +
                    "email, address, membership_level_id, total_active_deposit, is_active) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, customer.getCustomerCode());
            pstmt.setString(2, customer.getFullName());
            pstmt.setString(3, customer.getNicPassport());
            pstmt.setString(4, customer.getContactNo());
            pstmt.setString(5, customer.getEmail());
            pstmt.setString(6, customer.getAddress());
            pstmt.setInt(7, customer.getMembershipLevelId());
            pstmt.setBigDecimal(8, customer.getTotalActiveDeposit());
            pstmt.setBoolean(9, customer.isActive());
            
            pstmt.executeUpdate();
            
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    customer.setCustomerId(rs.getInt(1));
                }
            }
        }
    }

    public void update(Customer customer) throws SQLException {
        String sql = "UPDATE customer SET customer_code = ?, full_name = ?, nic_passport = ?, " +
                    "contact_no = ?, email = ?, address = ?, membership_level_id = ?, " +
                    "total_active_deposit = ?, is_active = ? WHERE customer_id = ?";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, customer.getCustomerCode());
            pstmt.setString(2, customer.getFullName());
            pstmt.setString(3, customer.getNicPassport());
            pstmt.setString(4, customer.getContactNo());
            pstmt.setString(5, customer.getEmail());
            pstmt.setString(6, customer.getAddress());
            pstmt.setInt(7, customer.getMembershipLevelId());
            pstmt.setBigDecimal(8, customer.getTotalActiveDeposit());
            pstmt.setBoolean(9, customer.isActive());
            pstmt.setInt(10, customer.getCustomerId());
            
            pstmt.executeUpdate();
        }
    }

    public void updateTotalDeposit(int customerId, BigDecimal amount) throws SQLException {
        String sql = "UPDATE customer SET total_active_deposit = total_active_deposit + ? " +
                    "WHERE customer_id = ?";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setBigDecimal(1, amount);
            pstmt.setInt(2, customerId);
            pstmt.executeUpdate();
        }
    }

    public void delete(int customerId) throws SQLException {
        String sql = "UPDATE customer SET is_active = FALSE WHERE customer_id = ?";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, customerId);
            pstmt.executeUpdate();
        }
    }

    public boolean codeExists(String code, Integer excludeId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM customer WHERE customer_code = ? AND customer_id != ?";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, code);
            pstmt.setInt(2, excludeId == null ? 0 : excludeId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    public boolean nicExists(String nic, Integer excludeId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM customer WHERE nic_passport = ? AND customer_id != ?";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nic);
            pstmt.setInt(2, excludeId == null ? 0 : excludeId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    public String generateNextCode() throws SQLException {
        String sql = "SELECT customer_code FROM customer ORDER BY customer_id DESC LIMIT 1";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                String lastCode = rs.getString("customer_code");
                int number = Integer.parseInt(lastCode.substring(3)) + 1;
                return String.format("CUS%03d", number);
            }
        }
        return "CUS001";
    }

    private Customer extractCustomerFromResultSet(ResultSet rs) throws SQLException {
        Customer customer = new Customer();
        customer.setCustomerId(rs.getInt("customer_id"));
        customer.setCustomerCode(rs.getString("customer_code"));
        customer.setFullName(rs.getString("full_name"));
        customer.setNicPassport(rs.getString("nic_passport"));
        customer.setContactNo(rs.getString("contact_no"));
        customer.setEmail(rs.getString("email"));
        customer.setAddress(rs.getString("address"));
        customer.setMembershipLevelId(rs.getInt("membership_level_id"));
        customer.setTotalActiveDeposit(rs.getBigDecimal("total_active_deposit"));
        customer.setActive(rs.getBoolean("is_active"));
        customer.setCreatedAt(rs.getTimestamp("created_at"));
        customer.setMembershipLevelName(rs.getString("membership_level_name"));
        return customer;
    }
}