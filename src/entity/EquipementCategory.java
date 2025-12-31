package entity;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class EquipmentCategory {
    private int categoryId;
    private String categoryName;
    private String description;
    private BigDecimal basePriceFactor;
    private BigDecimal weekendMultiplier;
    private BigDecimal defaultLateFeePerDay;
    private boolean isActive;
    private Timestamp createdAt;

    // Constructors
    public EquipmentCategory() {
        this.basePriceFactor = BigDecimal.ONE;
        this.weekendMultiplier = new BigDecimal("1.20");
        this.defaultLateFeePerDay = BigDecimal.ZERO;
    }

    public EquipmentCategory(int categoryId, String categoryName, String description,
                            BigDecimal basePriceFactor, BigDecimal weekendMultiplier,
                            BigDecimal defaultLateFeePerDay, boolean isActive, 
                            Timestamp createdAt) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.description = description;
        this.basePriceFactor = basePriceFactor;
        this.weekendMultiplier = weekendMultiplier;
        this.defaultLateFeePerDay = defaultLateFeePerDay;
        this.isActive = isActive;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getBasePriceFactor() {
        return basePriceFactor;
    }

    public void setBasePriceFactor(BigDecimal basePriceFactor) {
        this.basePriceFactor = basePriceFactor;
    }

    public BigDecimal getWeekendMultiplier() {
        return weekendMultiplier;
    }

    public void setWeekendMultiplier(BigDecimal weekendMultiplier) {
        this.weekendMultiplier = weekendMultiplier;
    }

    public BigDecimal getDefaultLateFeePerDay() {
        return defaultLateFeePerDay;
    }

    public void setDefaultLateFeePerDay(BigDecimal defaultLateFeePerDay) {
        this.defaultLateFeePerDay = defaultLateFeePerDay;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return categoryName;
    }
}


// ==================== MembershipLevel.java ====================
// Copy this entire section into: src/entity/MembershipLevel.java

package entity;

import java.math.BigDecimal;

public class MembershipLevel {
    private int levelId;
    private String levelName;
    private BigDecimal discountPercentage;
    private String description;
    private boolean isActive;

    // Constructors
    public MembershipLevel() {
        this.discountPercentage = BigDecimal.ZERO;
    }

    public MembershipLevel(int levelId, String levelName, BigDecimal discountPercentage,
                          String description, boolean isActive) {
        this.levelId = levelId;
        this.levelName = levelName;
        this.discountPercentage = discountPercentage;
        this.description = description;
        this.isActive = isActive;
    }

    // Getters and Setters
    public int getLevelId() {
        return levelId;
    }

    public void setLevelId(int levelId) {
        this.levelId = levelId;
    }

    public String getLevelName() {
        return levelName;
    }

    public void setLevelName(String levelName) {
        this.levelName = levelName;
    }

    public BigDecimal getDiscountPercentage() {
        return discountPercentage;
    }

    public void setDiscountPercentage(BigDecimal discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public String toString() {
        return levelName;
    }
}
