# E-Commerce Shopping Cart System

## 🎯 Project Overview

A professional, production-ready E-Commerce Shopping Cart application built with Java, demonstrating advanced Object-Oriented Programming (OOP) principles, design patterns, and software engineering best practices.

## 🏆 Perfect for Portfolio

This project showcases:
- **Clean Architecture**: Separation of concerns with model, service, and utility layers
- **Design Patterns**: Singleton, Factory, Strategy, Template Method
- **SOLID Principles**: Single Responsibility, Open/Closed, Liskov Substitution, Interface Segregation, Dependency Inversion
- **OOP Mastery**: Encapsulation, Inheritance, Polymorphism, Abstraction
- **Professional Code**: Well-documented, maintainable, and scalable

---

## ✨ Core Features

### 1. Product Catalog Management
- **Browse by Category**: Electronics, Clothing, Books, Home & Kitchen, Sports
- **Search Functionality**: Find products by name or description
- **Product Details**: Comprehensive information with pricing and stock levels
- **Admin Controls**: Add, update, delete products

### 2. Shopping Cart System
- **Add/Remove Items**: Dynamic cart management
- **Quantity Updates**: Adjust quantities easily
- **Real-time Totals**: Automatic calculation of subtotals and totals
- **Stock Validation**: Prevents overselling
- **Cart Persistence**: Maintains cart across sessions

### 3. User Authentication
- **Multi-role System**: Customer and Admin roles
- **Secure Registration**: Password validation and email verification
- **Profile Management**: Update personal information
- **Session Management**: Secure login/logout

### 4. Order Processing
- **Complete Checkout Flow**: Multi-step order placement
- **Order Tracking**: Real-time status updates
- **Order History**: View past purchases
- **Order Management**: Cancel orders (within allowed status)
- **Status Workflow**: Pending → Confirmed → Shipped → Delivered

### 5. Discount Coupon System
- **Multiple Coupon Types**:
  - **Percentage Discount**: e.g., 20% off
  - **Fixed Amount**: e.g., $50 off
- **Validation Rules**:
  - Minimum purchase requirements
  - Usage limits
  - Expiration dates
  - Maximum discount caps
- **Automatic Application**: Discount calculated at checkout

### 6. Invoice Generation
- **Professional Format**: Detailed invoice with company info
- **Itemized List**: Complete breakdown of purchases
- **Payment Details**: Method and status
- **Print-ready**: Formatted for printing

### 7. Payment Methods
- Credit Card
- Debit Card
- PayPal
- Wallet Balance
- Cash on Delivery

### 8. Admin Dashboard
- View all products and orders
- Update order status
- Monitor low stock items
- Add new products
- Manage inventory

---

## 🏗️ Architecture & Design

### Project Structure
```
src/
└── com/
    └── ecommerce/
        ├── model/              # Domain models
        │   ├── User.java       # Abstract base class (Inheritance)
        │   ├── Customer.java   # Customer entity
        │   ├── Admin.java      # Admin entity
        │   ├── CartItem.java   # Cart item entity
        │   ├── ShoppingCart.java # Shopping cart logic
        │   ├── Coupon.java     # Abstract coupon class (Polymorphism)
        │   ├── PercentageCoupon.java # Percentage discount
        │   ├── FixedAmountCoupon.java # Fixed discount
        │   ├── Order.java      # Order entity
        │   ├── OrderItem.java  # Order item entity
        │   ├── OrderStatus.java # Enum for order status
        │   └── PaymentMethod.java # Enum for payment methods
        │
        ├── service/            # Business logic layer
        │   ├── AuthService.java # Authentication & authorization
        │   ├── ProductService.java # Product management
        │   ├── CartService.java # Cart operations
        │   └── OrderService.java # Order processing
        │
        ├── util/               # Utility classes
        │   ├── DatabaseSimulator.java # In-memory database
        │   ├── InvoiceGenerator.java # Invoice generation
        │   └── ConsoleHelper.java # Console I/O helper
        │
        └── ECommerceApplication.java # Main application
```

### Design Patterns Implemented

1. **Singleton Pattern**: Database simulator (single instance)
2. **Factory Pattern**: User creation (Customer/Admin)
3. **Strategy Pattern**: Payment methods, Coupon types
4. **Template Method**: Invoice generation
5. **Repository Pattern**: Service layer for data access

### OOP Principles Demonstrated

#### 1. Encapsulation
- Private fields with public getters/setters
- Data hiding and controlled access
- Example: `Product` class with private fields

#### 2. Inheritance
- `User` abstract base class
- `Customer` and `Admin` extend `User`
- `Coupon` abstract class with `PercentageCoupon` and `FixedAmountCoupon`

#### 3. Polymorphism
- Method overriding: `calculateDiscount()` in coupon classes
- Method overloading: Multiple constructors
- Runtime polymorphism: `User` references to `Customer`/`Admin`

#### 4. Abstraction
- Abstract classes: `User`, `Coupon`
- Abstract methods: `calculateDiscount()`, `getRole()`, `getCouponType()`
- Hiding complex implementation details

---

## 🚀 How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Any Java IDE (IntelliJ IDEA, Eclipse, VS Code) or command line

### Compilation & Execution

#### Using Command Line:
```bash
# Navigate to src directory
cd src

# Compile all Java files
javac com/ecommerce/*.java com/ecommerce/**/*.java

# Run the application
java com.ecommerce.ECommerceApplication
```

#### Using IDE:
1. Import the project
2. Set `src` as the source folder
3. Run `ECommerceApplication.java`

---

## 👥 Demo Accounts

### Admin Account
- **Email**: admin@ecommerce.com
- **Password**: admin123

### Customer Accounts
- **Email**: alice@email.com | **Password**: pass123
- **Email**: bob@email.com | **Password**: pass123

### Demo Coupons
- **WELCOME20**: 20% off on orders above $100 (Max $50 off)
- **SAVE10**: 10% off on orders above $50 (Max $100 off)
- **FLAT50**: $50 off on orders above $200
- **SAVE25**: $25 off on orders above $100

---

## 📊 Sample Workflow

### Customer Journey:
1. **Register**: Create a new account
2. **Login**: Authenticate as customer
3. **Browse**: Explore products by category or search
4. **Add to Cart**: Select products and quantities
5. **Apply Coupon**: Enter discount code
6. **Checkout**: Choose payment method
7. **Order Placed**: Receive order confirmation
8. **View Invoice**: Download/print invoice
9. **Track Order**: Monitor order status

### Admin Journey:
1. **Login**: Authenticate as admin
2. **View Orders**: Monitor all customer orders
3. **Update Status**: Change order status (confirm/ship/deliver)
4. **Manage Products**: Add new products
5. **Monitor Stock**: Check low stock alerts

---

## 🔧 Technical Highlights

### Code Quality
- ✅ Comprehensive JavaDoc comments
- ✅ Descriptive variable and method names
- ✅ Consistent code formatting
- ✅ Error handling and validation
- ✅ No code duplication (DRY principle)

### Data Validation
- Email format validation
- Password strength checking (minimum 6 characters)
- Stock availability verification
- Price and quantity validation
- Coupon expiration and usage limit checks

### Business Logic
- Automatic late stock alerts (< 10 items)
- Coupon usage tracking
- Order status workflow enforcement
- Payment method validation
- Cart total calculations with discounts

---

## 🎓 Learning Outcomes

By studying this project, you will learn:

1. **OOP Fundamentals**
   - How to design class hierarchies
   - When to use abstract classes vs interfaces
   - Proper use of inheritance and composition

2. **Design Patterns**
   - Real-world application of design patterns
   - How patterns solve common problems
   - When to apply which pattern

3. **Clean Architecture**
   - Separation of concerns
   - Layer-based organization
   - Dependency management

4. **Best Practices**
   - SOLID principles in action
   - Code documentation
   - Error handling strategies

---

## 🔮 Future Enhancements

### Phase 1: Database Integration
- Replace in-memory storage with MySQL/PostgreSQL
- Implement JDBC for database operations
- Add connection pooling

### Phase 2: Web Interface
- Build REST API using Spring Boot
- Create React/Angular frontend
- Implement JWT authentication

### Phase 3: Advanced Features
- Product reviews and ratings
- Wishlist functionality
- Order recommendations
- Email notifications
- Multi-currency support
- Shipping integrations

### Phase 4: Microservices
- Break into microservices architecture
- Implement service discovery
- Add API gateway
- Use message queues (RabbitMQ/Kafka)

---

## 📝 Testing

### Manual Testing Checklist
- [ ] User registration with valid/invalid data
- [ ] Login with correct/incorrect credentials
- [ ] Browse products by category
- [ ] Search products by keyword
- [ ] Add/remove items from cart
- [ ] Update cart quantities
- [ ] Apply valid/invalid coupons
- [ ] Place order with different payment methods
- [ ] View order history
- [ ] Cancel orders
- [ ] Admin: View all orders
- [ ] Admin: Update order status
- [ ] Admin: Add new products

### Test Scenarios
1. **Stock Management**: Try to add more items than available stock
2. **Coupon Validation**: Use expired or invalid coupons
3. **Order Cancellation**: Attempt to cancel shipped orders
4. **Wallet Payment**: Order with insufficient wallet balance
5. **Concurrent Operations**: Multiple cart operations

---

## 📄 License

This is a portfolio project for educational and demonstration purposes.

---

## 🙏 Acknowledgments

This project demonstrates professional Java development practices suitable for:
- Job interviews
- Portfolio presentations
- Academic projects
- Learning OOP and design patterns
- Understanding e-commerce systems

---

**⭐ If you find this project helpful, please star the repository!**

---

## 🎯 Key Takeaways

This project demonstrates:
1. **Professional Code Quality**: Production-ready, maintainable code
2. **OOP Mastery**: All four pillars in action
3. **Design Patterns**: Real-world pattern implementation
4. **Business Logic**: Complex e-commerce workflows
5. **Scalability**: Architecture ready for expansion
6. **Documentation**: Comprehensive comments and README

