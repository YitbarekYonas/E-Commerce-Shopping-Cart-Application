package ecommerce.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents an order in the system
 */
public class Order {
    private String orderId;
    private Customer customer;
    private List<OrderItem> items;
    private OrderStatus status;
    private Date orderDate;
    private Date deliveryDate;
    private double subtotal;
    private double discountAmount;
    private double totalAmount;
    private String shippingAddress;
    private PaymentMethod paymentMethod;
    private String couponCode;

    public Order(String orderId, Customer customer, List<CartItem> cartItems,
                 double subtotal, double discountAmount, String shippingAddress,
                 PaymentMethod paymentMethod, String couponCode) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = new ArrayList<>();
        
        // Convert cart items to order items
        for (CartItem cartItem : cartItems) {
            this.items.add(new OrderItem(
                cartItem.getProduct(),
                cartItem.getQuantity(),
                cartItem.getProduct().getPrice()
            ));
        }
        
        this.status = OrderStatus.PENDING;
        this.orderDate = new Date();
        this.subtotal = subtotal;
        this.discountAmount = discountAmount;
        this.totalAmount = subtotal - discountAmount;
        this.shippingAddress = shippingAddress;
        this.paymentMethod = paymentMethod;
        this.couponCode = couponCode;
    }

    // Getters
    public String getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<OrderItem> getItems() {
        return new ArrayList<>(items);
    }

    public OrderStatus getStatus() {
        return status;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public Date getDeliveryDate() {
        return deliveryDate;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public String getCouponCode() {
        return couponCode;
    }

    // Setters
    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    /**
     * Gets total number of items in order
     */
    public int getTotalItems() {
        return items.stream()
                .mapToInt(OrderItem::getQuantity)
                .sum();
    }

    /**
     * Confirms the order (changes status to CONFIRMED)
     */
    public void confirm() {
        if (status == OrderStatus.PENDING) {
            status = OrderStatus.CONFIRMED;
        }
    }

    /**
     * Ships the order (changes status to SHIPPED)
     */
    public void ship() {
        if (status == OrderStatus.CONFIRMED) {
            status = OrderStatus.SHIPPED;
        }
    }

    /**
     * Delivers the order (changes status to DELIVERED)
     */
    public void deliver() {
        if (status == OrderStatus.SHIPPED) {
            status = OrderStatus.DELIVERED;
            deliveryDate = new Date();
        }
    }

    /**
     * Cancels the order
     */
    public boolean cancel() {
        if (status == OrderStatus.PENDING || status == OrderStatus.CONFIRMED) {
            status = OrderStatus.CANCELLED;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("Order[ID=%s, Customer=%s, Items=%d, Total=$%.2f, Status=%s]",
                orderId, customer.getFullName(), getTotalItems(), totalAmount, status);
    }
}
