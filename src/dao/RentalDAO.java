package dao;

import entity.Rental;
import entity.Rental.PaymentStatus;
import entity.Rental.RentalStatus;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RentalDAO {

    public Rental findById(int rentalId) throws SQLException {
        String sql = "SELECT r.*, e.equipment_code, " +
                    "CONCAT(e.brand, ' ', e.model) as equipment_details, " +
                    "c.full_name as customer_name, b.branch_name " +
                    "FROM rental r " +
                    "JOIN equipment e ON r.equipment_id = e.equipment_id " +
                    "JOIN customer c ON r.customer_id = c.customer_id " +
                    "JOIN branch b ON r.branch_id = b.branch_id " +
                    "WHERE r.rental_id = ?";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, rentalId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractRentalFromResultSet(rs);
                }
            }
        }
        return null;
    }

    public List<Rental> findByBranch(int branchId) throws SQLException {
        return findByBranchAndStatus(branchId, null);
    }

    public List<Rental> findByBranchAndStatus(int branchId, RentalStatus status) throws SQLException {
        StringBuilder sql = new StringBuilder(
            "SELECT r.*, e.equipment_code, " +
            "CONCAT(e.brand, ' ', e.model) as equipment_details, " +
            "c.full_name as customer_name, b.branch_name " +
            "FROM rental r " +
            "JOIN equipment e ON r.equipment_id = e.equipment_id " +
            "JOIN customer c ON r.customer_id = c.customer_id " +
            "JOIN branch b ON r.branch_id = b.branch_id " +
            "WHERE r.branch_id = ? ");
        
        if (status != null) {
            sql.append("AND r.rental_status = ? ");
        }
        sql.append("ORDER BY r.created_at DESC");
        
        List<Rental> rentals = new ArrayList<>();
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {
            
            pstmt.setInt(1, branchId);
            if (status != null) {
                pstmt.setString(2, status.name());
            }
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    rentals.add(extractRentalFromResultSet(rs));
                }
            }
        }
        return rentals;
    }

    public List<Rental> findOverdue() throws SQLException {
        String sql = "SELECT r.*, e.equipment_code, " +
                    "CONCAT(e.brand, ' ', e.model) as equipment_details, " +
                    "c.full_name as customer_name, b.branch_name " +
                    "FROM rental r " +
                    "JOIN equipment e ON r.equipment_id = e.equipment_id " +
                    "JOIN customer c ON r.customer_id = c.customer_id " +
                    "JOIN branch b ON r.branch_id = b.branch_id " +
                    "WHERE r.rental_status = 'OVERDUE' " +
                    "ORDER BY r.end_date ASC";
        
        List<Rental> rentals = new ArrayList<>();
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                rentals.add(extractRentalFromResultSet(rs));
            }
        }
        return rentals;
    }

    public List<Rental> findByCustomer(int customerId) throws SQLException {
        String sql = "SELECT r.*, e.equipment_code, " +
                    "CONCAT(e.brand, ' ', e.model) as equipment_details, " +
                    "c.full_name as customer_name, b.branch_name " +
                    "FROM rental r " +
                    "JOIN equipment e ON r.equipment_id = e.equipment_id " +
                    "JOIN customer c ON r.customer_id = c.customer_id " +
                    "JOIN branch b ON r.branch_id = b.branch_id " +
                    "WHERE r.customer_id = ? " +
                    "ORDER BY r.created_at DESC";
        
        List<Rental> rentals = new ArrayList<>();
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, customerId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    rentals.add(extractRentalFromResultSet(rs));
                }
            }
        }
        return rentals;
    }

    public void save(Rental rental) throws SQLException {
        String sql = "INSERT INTO rental (rental_code, equipment_id, customer_id, branch_id, " +
                    "reservation_id, start_date, end_date, rental_amount, membership_discount, " +
                    "long_rental_discount, security_deposit, final_payable_amount, " +
                    "payment_status, rental_status, created_by) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, rental.getRentalCode());
            pstmt.setInt(2, rental.getEquipmentId());
            pstmt.setInt(3, rental.getCustomerId());
            pstmt.setInt(4, rental.getBranchId());
            if (rental.getReservationId() != null) {
                pstmt.setInt(5, rental.getReservationId());
            } else {
                pstmt.setNull(5, Types.INTEGER);
            }
            pstmt.setDate(6, rental.getStartDate());
            pstmt.setDate(7, rental.getEndDate());
            pstmt.setBigDecimal(8, rental.getRentalAmount());
            pstmt.setBigDecimal(9, rental.getMembershipDiscount());
            pstmt.setBigDecimal(10, rental.getLongRentalDiscount());
            pstmt.setBigDecimal(11, rental.getSecurityDeposit());
            pstmt.setBigDecimal(12, rental.getFinalPayableAmount());
            pstmt.setString(13, rental.getPaymentStatus().name());
            pstmt.setString(14, rental.getRentalStatus().name());
            pstmt.setInt(15, rental.getCreatedBy());
            
            pstmt.executeUpdate();
            
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    rental.setRentalId(rs.getInt(1));
                }
            }
        }
    }

    public void updateReturn(Rental rental) throws SQLException {
        String sql = "UPDATE rental SET actual_return_date = ?, late_fee = ?, " +
                    "damage_charge = ?, damage_description = ?, total_charges = ?, " +
                    "refund_amount = ?, additional_payment = ?, rental_status = ?, " +
                    "returned_by = ?, returned_at = CURRENT_TIMESTAMP " +
                    "WHERE rental_id = ?";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDate(1, rental.getActualReturnDate());
            pstmt.setBigDecimal(2, rental.getLateFee());
            pstmt.setBigDecimal(3, rental.getDamageCharge());
            pstmt.setString(4, rental.getDamageDescription());
            pstmt.setBigDecimal(5, rental.getTotalCharges());
            pstmt.setBigDecimal(6, rental.getRefundAmount());
            pstmt.setBigDecimal(7, rental.getAdditionalPayment());
            pstmt.setString(8, rental.getRentalStatus().name());
            pstmt.setInt(9, rental.getReturnedBy());
            pstmt.setInt(10, rental.getRentalId());
            
            pstmt.executeUpdate();
        }
    }

    public void updateOverdueStatus() throws SQLException {
        String sql = "UPDATE rental SET rental_status = 'OVERDUE' " +
                    "WHERE rental_status = 'ACTIVE' " +
                    "AND end_date < CURDATE()";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement()) {
            
            stmt.executeUpdate(sql);
        }
    }

    public String generateNextCode() throws SQLException {
        String sql = "SELECT rental_code FROM rental ORDER BY rental_id DESC LIMIT 1";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                String lastCode = rs.getString("rental_code");
                int number = Integer.parseInt(lastCode.substring(3)) + 1;
                return String.format("REN%03d", number);
            }
        }
        return "REN001";
    }

    private Rental extractRentalFromResultSet(ResultSet rs) throws SQLException {
        Rental rental = new Rental();
        rental.setRentalId(rs.getInt("rental_id"));
        rental.setRentalCode(rs.getString("rental_code"));
        rental.setEquipmentId(rs.getInt("equipment_id"));
        rental.setCustomerId(rs.getInt("customer_id"));
        rental.setBranchId(rs.getInt("branch_id"));
        
        int resId = rs.getInt("reservation_id");
        rental.setReservationId(rs.wasNull() ? null : resId);
        
        rental.setStartDate(rs.getDate("start_date"));
        rental.setEndDate(rs.getDate("end_date"));
        
        Date actualReturn = rs.getDate("actual_return_date");
        rental.setActualReturnDate(actualReturn);
        
        rental.setRentalAmount(rs.getBigDecimal("rental_amount"));
        rental.setMembershipDiscount(rs.getBigDecimal("membership_discount"));
        rental.setLongRentalDiscount(rs.getBigDecimal("long_rental_discount"));
        rental.setSecurityDeposit(rs.getBigDecimal("security_deposit"));
        rental.setFinalPayableAmount(rs.getBigDecimal("final_payable_amount"));
        rental.setPaymentStatus(PaymentStatus.valueOf(rs.getString("payment_status")));
        rental.setRentalStatus(RentalStatus.valueOf(rs.getString("rental_status")));
        rental.setLateFee(rs.getBigDecimal("late_fee"));
        rental.setDamageCharge(rs.getBigDecimal("damage_charge"));
        rental.setDamageDescription(rs.getString("damage_description"));
        rental.setTotalCharges(rs.getBigDecimal("total_charges"));
        rental.setRefundAmount(rs.getBigDecimal("refund_amount"));
        rental.setAdditionalPayment(rs.getBigDecimal("additional_payment"));
        rental.setCreatedBy(rs.getInt("created_by"));
        rental.setCreatedAt(rs.getTimestamp("created_at"));
        
        int returnedById = rs.getInt("returned_by");
        rental.setReturnedBy(rs.wasNull() ? null : returnedById);
        
        Timestamp returnedAt = rs.getTimestamp("returned_at");
        rental.setReturnedAt(returnedAt);
        
        rental.setEquipmentCode(rs.getString("equipment_code"));
        rental.setEquipmentDetails(rs.getString("equipment_details"));
        rental.setCustomerName(rs.getString("customer_name"));
        rental.setBranchName(rs.getString("branch_name"));
        
        return rental;
    }
}