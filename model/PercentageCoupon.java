package ecommerce.model;

import java.util.Date;

/**
 * Percentage-based discount coupon
 * Demonstrates inheritance and polymorphism
 */
public class PercentageCoupon extends Coupon {
    private double discountPercentage;
    private double maxDiscount;

    public PercentageCoupon(String couponCode, String description,
                            Date validFrom, Date validUntil,
                            double minimumPurchase, int usageLimit,
                            double discountPercentage, double maxDiscount) {
        super(couponCode, description, validFrom, validUntil, minimumPurchase, usageLimit);
        this.discountPercentage = discountPercentage;
        this.maxDiscount = maxDiscount;
    }

    public double getDiscountPercentage() {
        return discountPercentage;
    }

    public double getMaxDiscount() {
        return maxDiscount;
    }

    @Override
    public double calculateDiscount(double amount) {
        if (amount < getMinimumPurchase()) {
            return 0.0;
        }
        
        double discount = amount * (discountPercentage / 100.0);
        
        // Apply maximum discount cap if set
        if (maxDiscount > 0 && discount > maxDiscount) {
            discount = maxDiscount;
        }
        
        return discount;
    }

    @Override
    public String getCouponType() {
        return "PERCENTAGE";
    }

    @Override
    public String toString() {
        return String.format("PercentageCoupon[Code=%s, Discount=%.0f%%, Max=$%.2f]",
                getCouponCode(), discountPercentage, maxDiscount);
    }
}
