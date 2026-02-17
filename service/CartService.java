package ecommerce.service;

import ecommerce.model.*;
import ecommerce.util.DatabaseSimulator;

import java.util.Optional;

/**
 * Service class for shopping cart operations
 * Demonstrates business logic and state management
 */
public class CartService {
    private DatabaseSimulator database;
    private ProductService productService;

    public CartService(DatabaseSimulator database, ProductService productService) {
        this.database = database;
        this.productService = productService;
    }

    /**
     * Gets or creates cart for customer
     */
    public ShoppingCart getCart(Customer customer) {
        Optional<ShoppingCart> existingCart = database.getAllCarts().stream()
                .filter(cart -> cart.getCustomer().equals(customer))
                .findFirst();

        if (existingCart.isPresent()) {
            return existingCart.get();
        } else {
            String cartId = "CART" + System.currentTimeMillis();
            ShoppingCart newCart = new ShoppingCart(cartId, customer);
            database.addCart(newCart);
            return newCart;
        }
    }

    /**
     * Adds product to cart
     */
    public boolean addToCart(Customer customer, String productId, int quantity) {
        Optional<Product> product = productService.getProductById(productId);
        
        if (product.isEmpty()) {
            System.out.println("Product not found!");
            return false;
        }

        if (!product.get().isAvailable(quantity)) {
            System.out.println("Insufficient stock!");
            return false;
        }

        ShoppingCart cart = getCart(customer);
        boolean success = cart.addItem(product.get(), quantity);
        
        if (success) {
            System.out.println("Added to cart: " + product.get().getName() + " x " + quantity);
        }
        
        return success;
    }

    /**
     * Removes product from cart
     */
    public boolean removeFromCart(Customer customer, String productId) {
        ShoppingCart cart = getCart(customer);
        boolean success = cart.removeItem(productId);
        
        if (success) {
            System.out.println("Item removed from cart");
        }
        
        return success;
    }

    /**
     * Updates product quantity in cart
     */
    public boolean updateCartItem(Customer customer, String productId, int newQuantity) {
        ShoppingCart cart = getCart(customer);
        boolean success = cart.updateQuantity(productId, newQuantity);
        
        if (success) {
            System.out.println("Cart updated");
        } else {
            System.out.println("Failed to update cart");
        }
        
        return success;
    }

    /**
     * Applies coupon to cart
     */
    public boolean applyCoupon(Customer customer, String couponCode) {
        Optional<Coupon> coupon = database.getAllCoupons().stream()
                .filter(c -> c.getCouponCode().equalsIgnoreCase(couponCode))
                .findFirst();

        if (coupon.isEmpty()) {
            System.out.println("Invalid coupon code!");
            return false;
        }

        ShoppingCart cart = getCart(customer);
        
        if (!coupon.get().isValid()) {
            System.out.println("Coupon has expired or reached usage limit!");
            return false;
        }

        if (cart.getSubtotal() < coupon.get().getMinimumPurchase()) {
            System.out.println(String.format("Minimum purchase of $%.2f required!", 
                    coupon.get().getMinimumPurchase()));
            return false;
        }

        boolean success = cart.applyCoupon(coupon.get());
        
        if (success) {
            System.out.println(String.format("Coupon applied! You save $%.2f", 
                    cart.getDiscountAmount()));
        }
        
        return success;
    }

    /**
     * Removes coupon from cart
     */
    public void removeCoupon(Customer customer) {
        ShoppingCart cart = getCart(customer);
        cart.removeCoupon();
        System.out.println("Coupon removed");
    }

    /**
     * Clears entire cart
     */
    public void clearCart(Customer customer) {
        ShoppingCart cart = getCart(customer);
        cart.clear();
        System.out.println("Cart cleared");
    }

    /**
     * Displays cart contents
     */
    public void displayCart(Customer customer) {
        ShoppingCart cart = getCart(customer);
        
        if (cart.isEmpty()) {
            System.out.println("\nYour cart is empty!");
            return;
        }

        System.out.println("\n" + "=".repeat(80));
        System.out.println("SHOPPING CART");
        System.out.println("=".repeat(80));
        
        for (CartItem item : cart.getItems()) {
            System.out.printf("%-40s | Qty: %3d | $%8.2f | Total: $%8.2f\n",
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getProduct().getPrice(),
                    item.getTotalPrice());
        }
        
        System.out.println("-".repeat(80));
        System.out.printf("Subtotal: $%.2f\n", cart.getSubtotal());
        
        if (cart.getAppliedCoupon() != null) {
            System.out.printf("Discount (%s): -$%.2f\n", 
                    cart.getAppliedCoupon().getCouponCode(),
                    cart.getDiscountAmount());
        }
        
        System.out.printf("TOTAL: $%.2f\n", cart.getTotal());
        System.out.println("=".repeat(80) + "\n");
    }

    /**
     * Gets cart item count
     */
    public int getCartItemCount(Customer customer) {
        ShoppingCart cart = getCart(customer);
        return cart.getItemCount();
    }

    /**
     * Gets cart total
     */
    public double getCartTotal(Customer customer) {
        ShoppingCart cart = getCart(customer);
        return cart.getTotal();
    }
}
