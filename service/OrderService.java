package ecommerce.service;

import ecommerce.model.*;
import ecommerce.util.DatabaseSimulator;
import ecommerce.util.InvoiceGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service class for order processing
 * Demonstrates transaction management and business logic
 */
public class OrderService {
    private DatabaseSimulator database;
    private CartService cartService;
    private InvoiceGenerator invoiceGenerator;

    public OrderService(DatabaseSimulator database, CartService cartService) {
        this.database = database;
        this.cartService = cartService;
        this.invoiceGenerator = new InvoiceGenerator();
    }

    /**
     * Places an order from shopping cart
     */
    public Optional<Order> placeOrder(Customer customer, PaymentMethod paymentMethod) {
        ShoppingCart cart = cartService.getCart(customer);

        // Validate cart
        if (cart.isEmpty()) {
            System.out.println("Cart is empty!");
            return Optional.empty();
        }

        if (!cart.validateAvailability()) {
            System.out.println("Some items are out of stock!");
            return Optional.empty();
        }

        // Process payment
        if (!processPayment(customer, cart, paymentMethod)) {
            System.out.println("Payment failed!");
            return Optional.empty();
        }

        // Create order
        String orderId = "ORD" + System.currentTimeMillis();
        String couponCode = cart.getAppliedCoupon() != null ? 
                cart.getAppliedCoupon().getCouponCode() : null;

        Order order = new Order(
                orderId,
                customer,
                cart.getItems(),
                cart.getSubtotal(),
                cart.getDiscountAmount(),
                customer.getShippingAddress(),
                paymentMethod,
                couponCode
        );

        // Reduce stock for all items
        for (CartItem item : cart.getItems()) {
            item.getProduct().reduceStock(item.getQuantity());
        }

        // Mark coupon as used
        if (cart.getAppliedCoupon() != null) {
            cart.getAppliedCoupon().use();
        }

        // Save order
        database.addOrder(order);

        // Clear cart
        cart.clear();

        System.out.println("\n✓ Order placed successfully!");
        System.out.println("Order ID: " + orderId);

        return Optional.of(order);
    }

    /**
     * Processes payment based on payment method
     */
    private boolean processPayment(Customer customer, ShoppingCart cart, 
                                  PaymentMethod paymentMethod) {
        double amount = cart.getTotal();

        switch (paymentMethod) {
            case WALLET:
                if (customer.getWalletBalance() < amount) {
                    System.out.println("Insufficient wallet balance!");
                    return false;
                }
                customer.deductFromWallet(amount);
                System.out.println("✓ Payment processed from wallet");
                return true;

            case CREDIT_CARD:
            case DEBIT_CARD:
            case PAYPAL:
                // Simulate payment processing
                System.out.println("✓ Payment processed via " + paymentMethod);
                return true;

            case CASH_ON_DELIVERY:
                System.out.println("✓ Order placed with Cash on Delivery");
                return true;

            default:
                return false;
        }
    }

    /**
     * Gets all orders for a customer
     */
    public List<Order> getCustomerOrders(Customer customer) {
        return database.getAllOrders().stream()
                .filter(order -> order.getCustomer().equals(customer))
                .collect(Collectors.toList());
    }

    /**
     * Gets order by ID
     */
    public Optional<Order> getOrderById(String orderId) {
        return database.getAllOrders().stream()
                .filter(order -> order.getOrderId().equals(orderId))
                .findFirst();
    }

    /**
     * Gets all orders (Admin only)
     */
    public List<Order> getAllOrders() {
        return new ArrayList<>(database.getAllOrders());
    }

    /**
     * Gets orders by status
     */
    public List<Order> getOrdersByStatus(OrderStatus status) {
        return database.getAllOrders().stream()
                .filter(order -> order.getStatus() == status)
                .collect(Collectors.toList());
    }

    /**
     * Confirms an order (Admin)
     */
    public boolean confirmOrder(String orderId) {
        Optional<Order> order = getOrderById(orderId);
        if (order.isPresent()) {
            order.get().confirm();
            System.out.println("Order confirmed: " + orderId);
            return true;
        }
        return false;
    }

    /**
     * Ships an order (Admin)
     */
    public boolean shipOrder(String orderId) {
        Optional<Order> order = getOrderById(orderId);
        if (order.isPresent()) {
            order.get().ship();
            System.out.println("Order shipped: " + orderId);
            return true;
        }
        return false;
    }

    /**
     * Delivers an order (Admin)
     */
    public boolean deliverOrder(String orderId) {
        Optional<Order> order = getOrderById(orderId);
        if (order.isPresent()) {
            order.get().deliver();
            System.out.println("Order delivered: " + orderId);
            return true;
        }
        return false;
    }

    /**
     * Cancels an order
     */
    public boolean cancelOrder(String orderId) {
        Optional<Order> order = getOrderById(orderId);
        if (order.isPresent()) {
            if (order.get().cancel()) {
                // Restore stock
                for (OrderItem item : order.get().getItems()) {
                    item.getProduct().addStock(item.getQuantity());
                }
                System.out.println("Order cancelled: " + orderId);
                return true;
            } else {
                System.out.println("Cannot cancel order in current status");
            }
        }
        return false;
    }

    /**
     * Generates invoice for an order
     */
    public void generateInvoice(String orderId) {
        Optional<Order> order = getOrderById(orderId);
        if (order.isPresent()) {
            invoiceGenerator.generateInvoice(order.get());
        } else {
            System.out.println("Order not found!");
        }
    }

    /**
     * Displays order details
     */
    public void displayOrderDetails(String orderId) {
        Optional<Order> order = getOrderById(orderId);
        if (order.isEmpty()) {
            System.out.println("Order not found!");
            return;
        }

        Order o = order.get();
        System.out.println("\n" + "=".repeat(80));
        System.out.println("ORDER DETAILS");
        System.out.println("=".repeat(80));
        System.out.println("Order ID: " + o.getOrderId());
        System.out.println("Customer: " + o.getCustomer().getFullName());
        System.out.println("Order Date: " + o.getOrderDate());
        System.out.println("Status: " + o.getStatus());
        System.out.println("Payment Method: " + o.getPaymentMethod());
        System.out.println("\nShipping Address:");
        System.out.println(o.getShippingAddress());
        System.out.println("\nItems:");
        System.out.println("-".repeat(80));
        
        for (OrderItem item : o.getItems()) {
            System.out.printf("%-40s | Qty: %3d | $%8.2f | Total: $%8.2f\n",
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getPriceAtPurchase(),
                    item.getTotalPrice());
        }
        
        System.out.println("-".repeat(80));
        System.out.printf("Subtotal: $%.2f\n", o.getSubtotal());
        
        if (o.getDiscountAmount() > 0) {
            System.out.printf("Discount: -$%.2f\n", o.getDiscountAmount());
        }
        
        System.out.printf("TOTAL: $%.2f\n", o.getTotalAmount());
        System.out.println("=".repeat(80) + "\n");
    }
}
