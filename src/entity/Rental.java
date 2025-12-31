package entity;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

public class Rental {
    private int rentalId;
    private String rentalCode;
    private int equipmentId;
    private int customerId;
    private int branchId;
    private Integer reservationId;
    private Date startDate;
    private Date endDate;
    private Date actualReturnDate;
    
    // Pricing breakdown
    private BigDecimal rentalAmount;
    private BigDecimal membershipDiscount;
    private BigDecimal longRentalDiscount;
    private BigDecimal securityDeposit;
    private BigDecimal finalPayableAmount;
    
    // Payment and status
    private PaymentStatus paymentStatus;
    private RentalStatus rentalStatus;
    
    // Return details
    private BigDecimal lateFee;
    private BigDecimal damageCharge;
    private String damageDescription;
    private BigDecimal totalCharges;
    private BigDecimal refundAmount;
    private BigDecimal additionalPayment;
    
    private int createdBy;
    private Timestamp createdAt;
    private Integer returnedBy;
    private Timestamp returnedAt;

    // Additional fields for display
    private String equipmentCode;
    private String equipmentDetails;
    private String customerName;
    private String branchName;

    // Enums
    public enum PaymentStatus {
        PAID, PARTIALLY_PAID, UNPAID
    }

    public enum RentalStatus {
        ACTIVE, RETURNED, OVERDUE, CANCELLED
    }

    // Constructors
    public Rental() {
        this.rentalAmount = BigDecimal.ZERO;
        this.membershipDiscount = BigDecimal.ZERO;
        this.longRentalDiscount = BigDecimal.ZERO;
        this.securityDeposit = BigDecimal.ZERO;
        this.finalPayableAmount = BigDecimal.ZERO;
        this.lateFee = BigDecimal.ZERO;
        this.damageCharge = BigDecimal.ZERO;
        this.totalCharges = BigDecimal.ZERO;
        this.refundAmount = BigDecimal.ZERO;
        this.additionalPayment = BigDecimal.ZERO;
        this.paymentStatus = PaymentStatus.UNPAID;
        this.rentalStatus = RentalStatus.ACTIVE;
    }

    // Full constructor
    public Rental(int rentalId, String rentalCode, int equipmentId, int customerId,
                 int branchId, Integer reservationId, Date startDate, Date endDate,
                 Date actualReturnDate, BigDecimal rentalAmount, BigDecimal membershipDiscount,
                 BigDecimal longRentalDiscount, BigDecimal securityDeposit,
                 BigDecimal finalPayableAmount, PaymentStatus paymentStatus,
                 RentalStatus rentalStatus, BigDecimal lateFee, BigDecimal damageCharge,
                 String damageDescription, BigDecimal totalCharges, BigDecimal refundAmount,
                 BigDecimal additionalPayment, int createdBy, Timestamp createdAt,
                 Integer returnedBy, Timestamp returnedAt) {
        this.rentalId = rentalId;
        this.rentalCode = rentalCode;
        this.equipmentId = equipmentId;
        this.customerId = customerId;
        this.branchId = branchId;
        this.reservationId = reservationId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.actualReturnDate = actualReturnDate;
        this.rentalAmount = rentalAmount;
        this.membershipDiscount = membershipDiscount;
        this.longRentalDiscount = longRentalDiscount;
        this.securityDeposit = securityDeposit;
        this.finalPayableAmount = finalPayableAmount;
        this.paymentStatus = paymentStatus;
        this.rentalStatus = rentalStatus;
        this.lateFee = lateFee;
        this.damageCharge = damageCharge;
        this.damageDescription = damageDescription;
        this.totalCharges = totalCharges;
        this.refundAmount = refundAmount;
        this.additionalPayment = additionalPayment;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
        this.returnedBy = returnedBy;
        this.returnedAt = returnedAt;
    }

    // Getters and Setters
    public int getRentalId() {
        return rentalId;
    }

    public void setRentalId(int rentalId) {
        this.rentalId = rentalId;
    }

    public String getRentalCode() {
        return rentalCode;
    }

    public void setRentalCode(String rentalCode) {
        this.rentalCode = rentalCode;
    }

    public int getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(int equipmentId) {
        this.equipmentId = equipmentId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getBranchId() {
        return branchId;
    }

    public void setBranchId(int branchId) {
        this.branchId = branchId;
    }

    public Integer getReservationId() {
        return reservationId;
    }

    public void setReservationId(Integer reservationId) {
        this.reservationId = reservationId;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Date getActualReturnDate() {
        return actualReturnDate;
    }

    public void setActualReturnDate(Date actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
    }

    public BigDecimal getRentalAmount() {
        return rentalAmount;
    }

    public void setRentalAmount(BigDecimal rentalAmount) {
        this.rentalAmount = rentalAmount;
    }

    public BigDecimal getMembershipDiscount() {
        return membershipDiscount;
    }

    public void setMembershipDiscount(BigDecimal membershipDiscount) {
        this.membershipDiscount = membershipDiscount;
    }

    public BigDecimal getLongRentalDiscount() {
        return longRentalDiscount;
    }

    public void setLongRentalDiscount(BigDecimal longRentalDiscount) {
        this.longRentalDiscount = longRentalDiscount;
    }

    public BigDecimal getSecurityDeposit() {
        return securityDeposit;
    }

    public void setSecurityDeposit(BigDecimal securityDeposit) {
        this.securityDeposit = securityDeposit;
    }

    public BigDecimal getFinalPayableAmount() {
        return finalPayableAmount;
    }

    public void setFinalPayableAmount(BigDecimal finalPayableAmount) {
        this.finalPayableAmount = finalPayableAmount;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public RentalStatus getRentalStatus() {
        return rentalStatus;
    }

    public void setRentalStatus(RentalStatus rentalStatus) {
        this.rentalStatus = rentalStatus;
    }

    public BigDecimal getLateFee() {
        return lateFee;
    }

    public void setLateFee(BigDecimal lateFee) {
        this.lateFee = lateFee;
    }

    public BigDecimal getDamageCharge() {
        return damageCharge;
    }

    public void setDamageCharge(BigDecimal damageCharge) {
        this.damageCharge = damageCharge;
    }

    public String getDamageDescription() {
        return damageDescription;
    }

    public void setDamageDescription(String damageDescription) {
        this.damageDescription = damageDescription;
    }

    public BigDecimal getTotalCharges() {
        return totalCharges;
    }

    public void setTotalCharges(BigDecimal totalCharges) {
        this.totalCharges = totalCharges;
    }

    public BigDecimal getRefundAmount() {
        return refundAmount;
    }

    public void setRefundAmount(BigDecimal refundAmount) {
        this.refundAmount = refundAmount;
    }

    public BigDecimal getAdditionalPayment() {
        return additionalPayment;
    }

    public void setAdditionalPayment(BigDecimal additionalPayment) {
        this.additionalPayment = additionalPayment;
    }

    public int getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(int createdBy) {
        this.createdBy = createdBy;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public Integer getReturnedBy() {
        return returnedBy;
    }

    public void setReturnedBy(Integer returnedBy) {
        this.returnedBy = returnedBy;
    }

    public Timestamp getReturnedAt() {
        return returnedAt;
    }

    public void setReturnedAt(Timestamp returnedAt) {
        this.returnedAt = returnedAt;
    }

    public String getEquipmentCode() {
        return equipmentCode;
    }

    public void setEquipmentCode(String equipmentCode) {
        this.equipmentCode = equipmentCode;
    }

    public String getEquipmentDetails() {
        return equipmentDetails;
    }

    public void setEquipmentDetails(String equipmentDetails) {
        this.equipmentDetails = equipmentDetails;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    @Override
    public String toString() {
        return rentalCode;
    }
}