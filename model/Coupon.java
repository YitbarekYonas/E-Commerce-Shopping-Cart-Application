package ecommerce.model;

import java.util.Date;

/**
 * Abstract base class for discount coupons
 * Demonstrates abstraction and polymorphism
 */
public abstract class Coupon {
    private String couponCode;
    private String description;
    private Date validFrom;
    private Date validUntil;
    private double minimumPurchase;
    private int usageLimit;
    private int timesUsed;
    private boolean isActive;

    public Coupon(String couponCode, String description, 
                  Date validFrom, Date validUntil, 
                  double minimumPurchase, int usageLimit) {
        this.couponCode = couponCode;
        this.description = description;
        this.validFrom = validFrom;
        this.validUntil = validUntil;
        this.minimumPurchase = minimumPurchase;
        this.usageLimit = usageLimit;
        this.timesUsed = 0;
        this.isActive = true;
    }

    // Getters
    public String getCouponCode() {
        return couponCode;
    }

    public String getDescription() {
        return description;
    }

    public Date getValidFrom() {
        return validFrom;
    }

    public Date getValidUntil() {
        return validUntil;
    }

    public double getMinimumPurchase() {
        return minimumPurchase;
    }

    public int getUsageLimit() {
        return usageLimit;
    }

    public int getTimesUsed() {
        return timesUsed;
    }

    public boolean isActive() {
        return isActive;
    }

    // Setters
    public void setDescription(String description) {
        this.description = description;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    /**
     * Abstract method to calculate discount
     * Must be implemented by subclasses
     * @param amount Original amount
     * @return Discount amount
     */
    public abstract double calculateDiscount(double amount);

    /**
     * Gets the type of coupon
     * @return Coupon type
     */
    public abstract String getCouponType();

    /**
     * Checks if coupon is currently valid
     * @return true if valid
     */
    public boolean isValid() {
        Date now = new Date();
        return isActive &&
               now.after(validFrom) &&
               now.before(validUntil) &&
               (usageLimit == -1 || timesUsed < usageLimit);
    }

    /**
     * Marks coupon as used
     * @return true if successfully used
     */
    public boolean use() {
        if (isValid()) {
            timesUsed++;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("Coupon[Code=%s, Type=%s, MinPurchase=$%.2f]",
                couponCode, getCouponType(), minimumPurchase);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Coupon coupon = (Coupon) obj;
        return couponCode.equals(coupon.couponCode);
    }

    @Override
    public int hashCode() {
        return couponCode.hashCode();
    }
}
