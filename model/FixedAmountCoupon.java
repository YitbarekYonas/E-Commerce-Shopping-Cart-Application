package ecommerce.model;

import java.util.Date;

/**
 * Fixed amount discount coupon
 * Demonstrates inheritance and polymorphism
 */
public class FixedAmountCoupon extends Coupon {
    private double discountAmount;

    public FixedAmountCoupon(String couponCode, String description,
                             Date validFrom, Date validUntil,
                             double minimumPurchase, int usageLimit,
                             double discountAmount) {
        super(couponCode, description, validFrom, validUntil, minimumPurchase, usageLimit);
        this.discountAmount = discountAmount;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    @Override
    public double calculateDiscount(double amount) {
        if (amount < getMinimumPurchase()) {
            return 0.0;
        }
        
        // Discount cannot exceed the purchase amount
        return Math.min(discountAmount, amount);
    }

    @Override
    public String getCouponType() {
        return "FIXED_AMOUNT";
    }

    @Override
    public String toString() {
        return String.format("FixedAmountCoupon[Code=%s, Discount=$%.2f]",
                getCouponCode(), discountAmount);
    }
}
