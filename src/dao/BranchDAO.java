package dao;

import entity.Branch;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BranchDAO {

    public Branch findById(int branchId) throws SQLException {
        String sql = "SELECT * FROM branch WHERE branch_id = ?";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, branchId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractBranchFromResultSet(rs);
                }
            }
        }
        return null;
    }

    public List<Branch> findAll() throws SQLException {
        String sql = "SELECT * FROM branch WHERE is_active = TRUE ORDER BY branch_name";
        List<Branch> branches = new ArrayList<>();
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                branches.add(extractBranchFromResultSet(rs));
            }
        }
        return branches;
    }

    public void save(Branch branch) throws SQLException {
        String sql = "INSERT INTO branch (branch_code, branch_name, address, contact_no, " +
                    "email, is_active) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, branch.getBranchCode());
            pstmt.setString(2, branch.getBranchName());
            pstmt.setString(3, branch.getAddress());
            pstmt.setString(4, branch.getContactNo());
            pstmt.setString(5, branch.getEmail());
            pstmt.setBoolean(6, branch.isActive());
            
            pstmt.executeUpdate();
            
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    branch.setBranchId(rs.getInt(1));
                }
            }
        }
    }

    public void update(Branch branch) throws SQLException {
        String sql = "UPDATE branch SET branch_code = ?, branch_name = ?, address = ?, " +
                    "contact_no = ?, email = ?, is_active = ? WHERE branch_id = ?";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, branch.getBranchCode());
            pstmt.setString(2, branch.getBranchName());
            pstmt.setString(3, branch.getAddress());
            pstmt.setString(4, branch.getContactNo());
            pstmt.setString(5, branch.getEmail());
            pstmt.setBoolean(6, branch.isActive());
            pstmt.setInt(7, branch.getBranchId());
            
            pstmt.executeUpdate();
        }
    }

    public void delete(int branchId) throws SQLException {
        String sql = "UPDATE branch SET is_active = FALSE WHERE branch_id = ?";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, branchId);
            pstmt.executeUpdate();
        }
    }

    public boolean codeExists(String code, Integer excludeId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM branch WHERE branch_code = ? AND branch_id != ?";
        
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

    private Branch extractBranchFromResultSet(ResultSet rs) throws SQLException {
        Branch branch = new Branch();
        branch.setBranchId(rs.getInt("branch_id"));
        branch.setBranchCode(rs.getString("branch_code"));
        branch.setBranchName(rs.getString("branch_name"));
        branch.setAddress(rs.getString("address"));
        branch.setContactNo(rs.getString("contact_no"));
        branch.setEmail(rs.getString("email"));
        branch.setActive(rs.getBoolean("is_active"));
        branch.setCreatedAt(rs.getTimestamp("created_at"));
        return branch;
    }
}