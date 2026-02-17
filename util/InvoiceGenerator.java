package ecommerce.util;

import ecommerce.model.Order;
import ecommerce.model.OrderItem;

import java.text.SimpleDateFormat;

/**
 * Generates invoice for orders
 * Demonstrates utility class pattern
 */
public class InvoiceGenerator {

    /**
     * Generates and prints an invoice for an order
     */
    public void generateInvoice(Order order) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                              INVOICE");
        System.out.println("=".repeat(80));
        System.out.println();
        
        // Company Info
        System.out.println("E-COMMERCE STORE");
        System.out.println("123 Business Street");
        System.out.println("New York, NY 10001");
        System.out.println("Phone: (555) 123-4567");
        System.out.println("Email: support@ecommerce.com");
        System.out.println();
        
        System.out.println("-".repeat(80));
        
        // Order Info
        System.out.println("Invoice No: INV-" + order.getOrderId());
        System.out.println("Order Date: " + formatDate(order.getOrderDate()));
        System.out.println();
        
        // Customer Info
        System.out.println("BILL TO:");
        System.out.println(order.getCustomer().getFullName());
        System.out.println(order.getCustomer().getEmail());
        System.out.println(order.getCustomer().getPhone());
        System.out.println();
        
        System.out.println("SHIP TO:");
        System.out.println(order.getShippingAddress());
        System.out.println();
        
        System.out.println("-".repeat(80));
        
        // Items Table Header
        System.out.printf("%-40s | %8s | %10s | %12s\n", 
                "ITEM", "QUANTITY", "UNIT PRICE", "TOTAL");
        System.out.println("-".repeat(80));
        
        // Items
        for (OrderItem item : order.getItems()) {
            System.out.printf("%-40s | %8d | $%9.2f | $%11.2f\n",
                    truncate(item.getProduct().getName(), 40),
                    item.getQuantity(),
                    item.getPriceAtPurchase(),
                    item.getTotalPrice());
        }
        
        System.out.println("-".repeat(80));
        
        // Totals
        System.out.printf("%62s $%11.2f\n", "Subtotal:", order.getSubtotal());
        
        if (order.getDiscountAmount() > 0) {
            System.out.printf("%62s -$%10.2f\n", 
                    "Discount (" + order.getCouponCode() + "):", 
                    order.getDiscountAmount());
        }
        
        System.out.println("-".repeat(80));
        System.out.printf("%62s $%11.2f\n", "TOTAL:", order.getTotalAmount());
        System.out.println("=".repeat(80));
        
        // Payment Info
        System.out.println("\nPayment Method: " + order.getPaymentMethod());
        System.out.println("Payment Status: PAID");
        System.out.println("Order Status: " + order.getStatus());
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                  Thank you for your purchase!");
        System.out.println("=".repeat(80) + "\n");
    }

    /**
     * Formats date to readable string
     */
    private String formatDate(java.util.Date date) {
        SimpleDateFormat formatter = new SimpleDateFormat("MMM dd, yyyy HH:mm");
        return formatter.format(date);
    }

    /**
     * Truncates string to specified length
     */
    private String truncate(String str, int length) {
        if (str.length() <= length) {
            return str;
        }
        return str.substring(0, length - 3) + "...";
    }
}
