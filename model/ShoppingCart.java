package ecommerce.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Represents a shopping cart
 * Demonstrates composition and business logic
 */
public class ShoppingCart {
    private String cartId;
    private Customer customer;
    private List<CartItem> items;
    private Coupon appliedCoupon;

    public ShoppingCart(String cartId, Customer customer) {
        this.cartId = cartId;
        this.customer = customer;
        this.items = new ArrayList<>();
        this.appliedCoupon = null;
    }

    // Getters
    public String getCartId() {
        return cartId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items); // Return copy for encapsulation
    }

    public Coupon getAppliedCoupon() {
        return appliedCoupon;
    }

    /**
     * Adds a product to the cart
     * @param product Product to add
     * @param quantity Quantity to add
     * @return true if successful
     */
    public boolean addItem(Product product, int quantity) {
        if (!product.isAvailable(quantity)) {
            return false;
        }

        // Check if product already exists in cart
        Optional<CartItem> existingItem = items.stream()
                .filter(item -> item.getProduct().equals(product))
                .findFirst();

        if (existingItem.isPresent()) {
            existingItem.get().increaseQuantity(quantity);
        } else {
            items.add(new CartItem(product, quantity));
        }
        return true;
    }

    /**
     * Removes a product from the cart
     * @param productId Product ID to remove
     * @return true if successful
     */
    public boolean removeItem(String productId) {
        return items.removeIf(item -> 
            item.getProduct().getProductId().equals(productId));
    }

    /**
     * Updates quantity of a product in cart
     * @param productId Product ID to update
     * @param newQuantity New quantity
     * @return true if successful
     */
    public boolean updateQuantity(String productId, int newQuantity) {
        Optional<CartItem> item = items.stream()
                .filter(i -> i.getProduct().getProductId().equals(productId))
                .findFirst();

        if (item.isPresent()) {
            if (newQuantity <= 0) {
                return removeItem(productId);
            }
            
            if (item.get().getProduct().isAvailable(newQuantity)) {
                item.get().setQuantity(newQuantity);
                return true;
            }
        }
        return false;
    }

    /**
     * Calculates subtotal (before discounts)
     * @return Subtotal amount
     */
    public double getSubtotal() {
        return items.stream()
                .mapToDouble(CartItem::getTotalPrice)
                .sum();
    }

    /**
     * Calculates discount amount from coupon
     * @return Discount amount
     */
    public double getDiscountAmount() {
        if (appliedCoupon != null && appliedCoupon.isValid()) {
            return appliedCoupon.calculateDiscount(getSubtotal());
        }
        return 0.0;
    }

    /**
     * Calculates total amount (after discounts)
     * @return Total amount
     */
    public double getTotal() {
        return getSubtotal() - getDiscountAmount();
    }

    /**
     * Gets total number of items in cart
     * @return Item count
     */
    public int getItemCount() {
        return items.stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }

    /**
     * Applies a coupon to the cart
     * @param coupon Coupon to apply
     * @return true if successful
     */
    public boolean applyCoupon(Coupon coupon) {
        if (coupon != null && coupon.isValid() && 
            getSubtotal() >= coupon.getMinimumPurchase()) {
            this.appliedCoupon = coupon;
            return true;
        }
        return false;
    }

    /**
     * Removes applied coupon
     */
    public void removeCoupon() {
        this.appliedCoupon = null;
    }

    /**
     * Clears all items from cart
     */
    public void clear() {
        items.clear();
        appliedCoupon = null;
    }

    /**
     * Checks if cart is empty
     * @return true if empty
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    /**
     * Validates that all items in cart are available
     * @return true if all items available
     */
    public boolean validateAvailability() {
        return items.stream().allMatch(CartItem::isAvailable);
    }

    @Override
    public String toString() {
        return String.format("ShoppingCart[ID=%s, Customer=%s, Items=%d, Total=$%.2f]",
                cartId, customer.getFullName(), getItemCount(), getTotal());
    }
}
