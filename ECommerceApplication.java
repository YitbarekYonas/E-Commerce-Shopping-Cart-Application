package ecommerce;

import ecommerce.model.*;
import ecommerce.service.*;
import ecommerce.util.*;

import java.util.List;

/**
 * Main application class with console-based UI
 * Entry point for the E-Commerce Shopping Cart application
 * 
 * @author Your Name
 * @version 1.0
 */
public class ECommerceApplication {
    private DatabaseSimulator database;
    private AuthService authService;
    private ProductService productService;
    private CartService cartService;
    private OrderService orderService;

    public ECommerceApplication() {
        this.database = new DatabaseSimulator();
        this.authService = new AuthService(database);
        this.productService = new ProductService(database);
        this.cartService = new CartService(database, productService);
        this.orderService = new OrderService(database, cartService);
    }

    public void start() {
        ConsoleHelper.printHeader("WELCOME TO E-COMMERCE SHOPPING CART");
        System.out.println("Your one-stop shop for everything!");
        System.out.println();

        while (true) {
            if (!authService.isLoggedIn()) {
                showMainMenu();
            } else if (authService.isCustomer()) {
                showCustomerMenu();
            } else if (authService.isAdmin()) {
                showAdminMenu();
            }
        }
    }

    /**
     * Main menu (before login)
     */
    private void showMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Browse Products (Guest)");
        System.out.println("4. Exit");
        
        int choice = ConsoleHelper.readInt("\nEnter your choice: ");

        switch (choice) {
            case 1:
                handleLogin();
                break;
            case 2:
                handleRegistration();
                break;
            case 3:
                browseProducts();
                break;
            case 4:
                System.out.println("\nThank you for visiting! Goodbye!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    /**
     * Customer menu (after login)
     */
    private void showCustomerMenu() {
        Customer customer = authService.getCurrentCustomer();
        System.out.println("\n=== CUSTOMER MENU ===");
        System.out.println("Welcome, " + customer.getFullName() + "!");
        System.out.println("Wallet Balance: $" + String.format("%.2f", customer.getWalletBalance()));
        System.out.println();
        System.out.println("1. Browse Products");
        System.out.println("2. View Cart (" + cartService.getCartItemCount(customer) + " items)");
        System.out.println("3. Checkout");
        System.out.println("4. My Orders");
        System.out.println("5. Add Money to Wallet");
        System.out.println("6. My Profile");
        System.out.println("7. Logout");
        
        int choice = ConsoleHelper.readInt("\nEnter your choice: ");

        switch (choice) {
            case 1:
                browseAndAddToCart();
                break;
            case 2:
                viewCart();
                break;
            case 3:
                checkout();
                break;
            case 4:
                viewMyOrders();
                break;
            case 5:
                addMoneyToWallet();
                break;
            case 6:
                viewProfile();
                break;
            case 7:
                authService.logout();
                System.out.println("\nLogged out successfully!");
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    /**
     * Admin menu
     */
    private void showAdminMenu() {
        Admin admin = authService.getCurrentAdmin();
        System.out.println("\n=== ADMIN MENU ===");
        System.out.println("Welcome, " + admin.getFullName() + "!");
        System.out.println();
        System.out.println("1. View All Products");
        System.out.println("2. Add Product");
        System.out.println("3. View All Orders");
        System.out.println("4. Update Order Status");
        System.out.println("5. View Low Stock Products");
        System.out.println("6. Logout");
        
        int choice = ConsoleHelper.readInt("\nEnter your choice: ");

        switch (choice) {
            case 1:
                viewAllProducts();
                break;
            case 2:
                addProduct();
                break;
            case 3:
                viewAllOrders();
                break;
            case 4:
                updateOrderStatus();
                break;
            case 5:
                viewLowStockProducts();
                break;
            case 6:
                authService.logout();
                System.out.println("\nLogged out successfully!");
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    /**
     * Handle user login
     */
    private void handleLogin() {
        ConsoleHelper.printHeader("LOGIN");
        
        String email = ConsoleHelper.readLine("Email: ");
        String password = ConsoleHelper.readLine("Password: ");

        if (authService.login(email, password)) {
            System.out.println("\n✓ Login successful!");
            System.out.println("Welcome, " + authService.getCurrentUser().getFullName() + "!");
        } else {
            System.out.println("\n✗ Invalid email or password!");
        }

        ConsoleHelper.pause();
    }

    /**
     * Handle user registration
     */
    private void handleRegistration() {
        ConsoleHelper.printHeader("REGISTER NEW ACCOUNT");
        
        String email = ConsoleHelper.readLine("Email: ");
        String password = ConsoleHelper.readLine("Password (min 6 characters): ");
        String firstName = ConsoleHelper.readLine("First Name: ");
        String lastName = ConsoleHelper.readLine("Last Name: ");
        String phone = ConsoleHelper.readLine("Phone: ");
        String address = ConsoleHelper.readLine("Address: ");

        if (authService.registerCustomer(email, password, firstName, lastName, 
                phone, address, address)) {
            System.out.println("\n✓ Registration successful! You can now login.");
        } else {
            System.out.println("\n✗ Registration failed! Email may already exist or password is too short.");
        }

        ConsoleHelper.pause();
    }

    /**
     * Browse products (Guest or Customer)
     */
    private void browseProducts() {
        ConsoleHelper.printHeader("PRODUCT CATALOG");
        
        // Show categories
        List<Category> categories = productService.getAllCategories();
        System.out.println("Categories:");
        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + ". " + categories.get(i).getName());
        }
        System.out.println((categories.size() + 1) + ". View All Products");
        System.out.println((categories.size() + 2) + ". Search Products");
        System.out.println("0. Back");

        int choice = ConsoleHelper.readInt("\nEnter your choice: ");

        if (choice == 0) {
            return;
        } else if (choice == categories.size() + 1) {
            displayProducts(productService.getAllProducts());
        } else if (choice == categories.size() + 2) {
            String keyword = ConsoleHelper.readLine("\nEnter search keyword: ");
            displayProducts(productService.searchProducts(keyword));
        } else if (choice > 0 && choice <= categories.size()) {
            String categoryId = categories.get(choice - 1).getCategoryId();
            displayProducts(productService.getProductsByCategory(categoryId));
        }

        ConsoleHelper.pause();
    }

    /**
     * Browse products and add to cart
     */
    private void browseAndAddToCart() {
        ConsoleHelper.printHeader("SHOP PRODUCTS");
        
        // Show categories
        List<Category> categories = productService.getAllCategories();
        System.out.println("Categories:");
        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + ". " + categories.get(i).getName());
        }
        System.out.println((categories.size() + 1) + ". View All Products");
        System.out.println((categories.size() + 2) + ". Search Products");
        System.out.println("0. Back");

        int choice = ConsoleHelper.readInt("\nEnter your choice: ");

        List<Product> products = null;

        if (choice == 0) {
            return;
        } else if (choice == categories.size() + 1) {
            products = productService.getAllProducts();
        } else if (choice == categories.size() + 2) {
            String keyword = ConsoleHelper.readLine("\nEnter search keyword: ");
            products = productService.searchProducts(keyword);
        } else if (choice > 0 && choice <= categories.size()) {
            String categoryId = categories.get(choice - 1).getCategoryId();
            products = productService.getProductsByCategory(categoryId);
        }

        if (products != null && !products.isEmpty()) {
            displayProducts(products);
            
            String productId = ConsoleHelper.readLine("\nEnter Product ID to add to cart (or 'cancel'): ");
            if (!productId.equalsIgnoreCase("cancel")) {
                int quantity = ConsoleHelper.readInt("Enter quantity: ");
                cartService.addToCart(authService.getCurrentCustomer(), productId, quantity);
            }
        } else {
            System.out.println("\nNo products found!");
        }

        ConsoleHelper.pause();
    }

    /**
     * Display list of products
     */
    private void displayProducts(List<Product> products) {
        if (products.isEmpty()) {
            System.out.println("\nNo products found!");
            return;
        }

        System.out.println("\n" + "=".repeat(100));
        System.out.printf("%-12s | %-35s | %-12s | %-8s | %-15s\n",
                "ID", "NAME", "PRICE", "STOCK", "CATEGORY");
        System.out.println("=".repeat(100));

        for (Product product : products) {
            System.out.printf("%-12s | %-35s | $%10.2f | %8d | %-15s\n",
                    product.getProductId(),
                    truncate(product.getName(), 35),
                    product.getPrice(),
                    product.getStockQuantity(),
                    product.getCategory().getName());
        }
        System.out.println("=".repeat(100));
    }

    /**
     * View shopping cart
     */
    private void viewCart() {
        Customer customer = authService.getCurrentCustomer();
        cartService.displayCart(customer);

        if (!cartService.getCart(customer).isEmpty()) {
            System.out.println("\n=== CART OPTIONS ===");
            System.out.println("1. Update Item Quantity");
            System.out.println("2. Remove Item");
            System.out.println("3. Apply Coupon");
            System.out.println("4. Remove Coupon");
            System.out.println("5. Clear Cart");
            System.out.println("0. Back");

            int choice = ConsoleHelper.readInt("\nEnter your choice: ");

            switch (choice) {
                case 1:
                    String updateId = ConsoleHelper.readLine("Enter Product ID: ");
                    int newQty = ConsoleHelper.readInt("Enter new quantity: ");
                    cartService.updateCartItem(customer, updateId, newQty);
                    break;
                case 2:
                    String removeId = ConsoleHelper.readLine("Enter Product ID: ");
                    cartService.removeFromCart(customer, removeId);
                    break;
                case 3:
                    applyCoupon();
                    break;
                case 4:
                    cartService.removeCoupon(customer);
                    break;
                case 5:
                    if (ConsoleHelper.readConfirmation("Are you sure you want to clear the cart?")) {
                        cartService.clearCart(customer);
                    }
                    break;
            }
        }

        ConsoleHelper.pause();
    }

    /**
     * Apply coupon to cart
     */
    private void applyCoupon() {
        Customer customer = authService.getCurrentCustomer();
        
        System.out.println("\nAvailable Coupons:");
        System.out.println("- WELCOME20: 20% off on orders above $100 (Max $50)");
        System.out.println("- SAVE10: 10% off on orders above $50 (Max $100)");
        System.out.println("- FLAT50: $50 off on orders above $200");
        System.out.println("- SAVE25: $25 off on orders above $100");
        
        String couponCode = ConsoleHelper.readLine("\nEnter coupon code: ");
        cartService.applyCoupon(customer, couponCode);
    }

    /**
     * Checkout process
     */
    private void checkout() {
        Customer customer = authService.getCurrentCustomer();
        ShoppingCart cart = cartService.getCart(customer);

        if (cart.isEmpty()) {
            System.out.println("\nYour cart is empty!");
            ConsoleHelper.pause();
            return;
        }

        cartService.displayCart(customer);

        System.out.println("\n=== SELECT PAYMENT METHOD ===");
        System.out.println("1. Credit Card");
        System.out.println("2. Debit Card");
        System.out.println("3. PayPal");
        System.out.println("4. Wallet Balance ($" + 
                String.format("%.2f", customer.getWalletBalance()) + ")");
        System.out.println("5. Cash on Delivery");
        System.out.println("0. Cancel");

        int choice = ConsoleHelper.readInt("\nEnter your choice: ");

        PaymentMethod paymentMethod = null;
        switch (choice) {
            case 1: paymentMethod = PaymentMethod.CREDIT_CARD; break;
            case 2: paymentMethod = PaymentMethod.DEBIT_CARD; break;
            case 3: paymentMethod = PaymentMethod.PAYPAL; break;
            case 4: paymentMethod = PaymentMethod.WALLET; break;
            case 5: paymentMethod = PaymentMethod.CASH_ON_DELIVERY; break;
            case 0: return;
            default:
                System.out.println("Invalid choice!");
                ConsoleHelper.pause();
                return;
        }

        if (ConsoleHelper.readConfirmation("\nConfirm order?")) {
            orderService.placeOrder(customer, paymentMethod)
                    .ifPresent(order -> orderService.generateInvoice(order.getOrderId()));
        }

        ConsoleHelper.pause();
    }

    /**
     * View customer's orders
     */
    private void viewMyOrders() {
        Customer customer = authService.getCurrentCustomer();
        List<Order> orders = orderService.getCustomerOrders(customer);

        if (orders.isEmpty()) {
            System.out.println("\nYou have no orders yet!");
        } else {
            ConsoleHelper.printHeader("MY ORDERS");
            
            for (Order order : orders) {
                System.out.printf("Order ID: %-15s | Date: %-20s | Total: $%8.2f | Status: %s\n",
                        order.getOrderId(),
                        order.getOrderDate(),
                        order.getTotalAmount(),
                        order.getStatus());
            }
            
            System.out.println();
            String orderId = ConsoleHelper.readLine("Enter Order ID to view details (or press Enter to skip): ");
            if (!orderId.isEmpty()) {
                orderService.displayOrderDetails(orderId);
                
                System.out.println("\n1. Generate Invoice");
                System.out.println("2. Cancel Order");
                System.out.println("0. Back");
                
                int choice = ConsoleHelper.readInt("\nEnter your choice: ");
                switch (choice) {
                    case 1:
                        orderService.generateInvoice(orderId);
                        break;
                    case 2:
                        if (ConsoleHelper.readConfirmation("Are you sure you want to cancel this order?")) {
                            orderService.cancelOrder(orderId);
                        }
                        break;
                }
            }
        }

        ConsoleHelper.pause();
    }

    /**
     * Add money to wallet
     */
    private void addMoneyToWallet() {
        Customer customer = authService.getCurrentCustomer();
        System.out.println("\nCurrent Wallet Balance: $" + 
                String.format("%.2f", customer.getWalletBalance()));
        
        double amount = ConsoleHelper.readDouble("Enter amount to add: $");
        if (amount > 0) {
            customer.addToWallet(amount);
            System.out.println("\n✓ $" + String.format("%.2f", amount) + " added to wallet!");
            System.out.println("New Balance: $" + String.format("%.2f", customer.getWalletBalance()));
        }

        ConsoleHelper.pause();
    }

    /**
     * View customer profile
     */
    private void viewProfile() {
        Customer customer = authService.getCurrentCustomer();
        ConsoleHelper.printHeader("MY PROFILE");
        
        System.out.println("Name: " + customer.getFullName());
        System.out.println("Email: " + customer.getEmail());
        System.out.println("Phone: " + customer.getPhone());
        System.out.println("Shipping Address: " + customer.getShippingAddress());
        System.out.println("Billing Address: " + customer.getBillingAddress());
        System.out.println("Wallet Balance: $" + String.format("%.2f", customer.getWalletBalance()));
        System.out.println("Registered: " + customer.getRegisteredDate());

        ConsoleHelper.pause();
    }

    /**
     * View all products (Admin)
     */
    private void viewAllProducts() {
        ConsoleHelper.printHeader("ALL PRODUCTS");
        displayProducts(productService.getAllProducts());
        ConsoleHelper.pause();
    }

    /**
     * Add new product (Admin)
     */
    private void addProduct() {
        ConsoleHelper.printHeader("ADD NEW PRODUCT");
        
        String productId = "PROD" + System.currentTimeMillis();
        String name = ConsoleHelper.readLine("Product Name: ");
        String description = ConsoleHelper.readLine("Description: ");
        double price = ConsoleHelper.readDouble("Price: $");
        int stock = ConsoleHelper.readInt("Initial Stock: ");
        
        List<Category> categories = productService.getAllCategories();
        System.out.println("\nCategories:");
        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + ". " + categories.get(i).getName());
        }
        
        int catChoice = ConsoleHelper.readInt("Select category: ");
        if (catChoice > 0 && catChoice <= categories.size()) {
            Category category = categories.get(catChoice - 1);
            Product product = new Product(productId, name, description, price, stock, category);
            
            if (productService.addProduct(product)) {
                System.out.println("\n✓ Product added successfully!");
            } else {
                System.out.println("\n✗ Failed to add product!");
            }
        }

        ConsoleHelper.pause();
    }

    /**
     * View all orders (Admin)
     */
    private void viewAllOrders() {
        ConsoleHelper.printHeader("ALL ORDERS");
        List<Order> orders = orderService.getAllOrders();

        if (orders.isEmpty()) {
            System.out.println("\nNo orders found!");
        } else {
            for (Order order : orders) {
                System.out.printf("ID: %-15s | Customer: %-20s | Total: $%8.2f | Status: %-10s\n",
                        order.getOrderId(),
                        order.getCustomer().getFullName(),
                        order.getTotalAmount(),
                        order.getStatus());
            }
        }

        ConsoleHelper.pause();
    }

    /**
     * Update order status (Admin)
     */
    private void updateOrderStatus() {
        String orderId = ConsoleHelper.readLine("\nEnter Order ID: ");
        
        System.out.println("\n1. Confirm Order");
        System.out.println("2. Ship Order");
        System.out.println("3. Deliver Order");
        System.out.println("4. Cancel Order");
        
        int choice = ConsoleHelper.readInt("\nEnter your choice: ");

        switch (choice) {
            case 1:
                orderService.confirmOrder(orderId);
                break;
            case 2:
                orderService.shipOrder(orderId);
                break;
            case 3:
                orderService.deliverOrder(orderId);
                break;
            case 4:
                orderService.cancelOrder(orderId);
                break;
        }

        ConsoleHelper.pause();
    }

    /**
     * View low stock products (Admin)
     */
    private void viewLowStockProducts() {
        ConsoleHelper.printHeader("LOW STOCK PRODUCTS");
        List<Product> lowStockProducts = productService.getLowStockProducts();
        
        if (lowStockProducts.isEmpty()) {
            System.out.println("\nNo low stock products!");
        } else {
            displayProducts(lowStockProducts);
        }

        ConsoleHelper.pause();
    }

    /**
     * Helper method to truncate strings
     */
    private String truncate(String str, int length) {
        if (str.length() <= length) {
            return str;
        }
        return str.substring(0, length - 3) + "...";
    }

    /**
     * Main method - Entry point
     */
    public static void main(String[] args) {
        ECommerceApplication app = new ECommerceApplication();
        app.start();
    }
}
