import model.Cart;
import model.Product;
import payment.*;
import service.CheckoutService;
import service.DiscountStrategy;
import service.InventoryManager;
import discount.*;

import java.math.BigDecimal;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final InventoryManager inventory = new InventoryManager();
    private static final Cart cart = new Cart();
    private static final CheckoutService checkoutService = new CheckoutService(inventory);
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeProducts();

        while (true) {
            printMainMenu();
            int choice = readInt(1, 6);
            switch (choice) {
                case 1 -> listProducts();
                case 2 -> addToCart();
                case 3 -> viewCart();
                case 4 -> checkout();
                case 5 -> viewOrders();
                case 6 -> {
                    System.out.println("Thank you for shopping with us!");
                    return;
                }
            }
        }

        private static void initializeProducts () {
            inventory.addProduct(new Product("P001", "Laptop", BigDecimal.valueOf(999.99), 5));
            inventory.addProduct(new Product("P002", "Mouse", BigDecimal.valueOf(19.99), 20));
            inventory.addProduct(new Product("P003", "Keyboard", BigDecimal.valueOf(49.99), 10));
            inventory.addProduct(new Product("P004", "Monitor", BigDecimal.valueOf(199.99), 3));
        }

        private static void printMainMenu () {
            System.out.println("\n===== Mini E-Commerce Console =====");
            System.out.println("1. List Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. View Orders");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
        }

        private static void addToCart () {
            listProducts();
            System.out.print("Enter product ID to add: ");
            String id = scanner.next().toUpperCase();
            Product product = inventory.getProduct(id);
            if (product == null) {
                System.out.println("Product not found.");
                return;
            }
            System.out.print("Enter quantity: ");
            int qty = readInt(1, Integer.MAX_VALUE);
            if (qty > product.getStockQuantity()) {
                System.out.println("Only " + product.getStockQuantity() + " in stock.");
                return;
            }
            cart.addProduct(product, qty);
            System.out.println(qty + " x " + product.getName() + " added to cart.");
        }

        private static void viewCart () {
            if (cart.isEmpty()) {
                System.out.println("Cart is empty.");
                return;
            }
            System.out.println("\n--- Cart Contents ---");
            cart.getItems().forEach(item -> System.out.println(item.getQuantity() + " x " +
                    item.getProduct().getName() + " @ $" + item.getProduct().getPrice() +
                    " = $" + item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity()))));
            System.out.println("Total: $" + cart.calculateTotal());
        }
        private static void checkout () {
            if (cart.isEmpty()) {
                System.out.println("Cannot checkout with empty cart.");
                return;
            }

            // 1. Choose discount
            DiscountStrategy discount = chooseDiscount();

            // 2. Choose payment method
            PaymentMethod payment = choosePaymentMethod();

            // 3. Perform checkout
            try {
                Order order = checkoutService.checkout(cart, discount, payment);
                System.out.println("\nCheckout successful! Order placed:");
                System.out.println(order);
            } catch (Exception e) {
                System.out.println("Checkout failed: " + e.getMessage());
            }
        }
        private static DiscountStrategy chooseDiscount () {
            System.out.println("\n--- Available Discounts ---");
            System.out.println("1. No Discount");
            System.out.println("2. 10% Off");
            System.out.println("3. $20 Off");
            System.out.print("Choose discount: ");
            int choice = readInt(1, 3);
            return switch (choice) {
                case 1 -> new NoDiscount();
                case 2 -> new PercentageDiscount(0.10);
                case 3 -> new FixedAmountDiscount(20);
                default -> new NoDiscount();
            };
        }

        private static PaymentMethod choosePaymentMethod() {
            System.out.println("\n--- Payment Methods ---");
            System.out.println("1. Credit Card");
            System.out.println("2. PayPal");
            System.out.println("3. Cash");
            System.out.print("Choose payment method: ");
            int choice = readInt(1, 3);
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter card number (16 digits): ");
                    String card = scanner.nextLine().trim();
                    System.out.print("Enter CVV (3 digits): ");
                    String cvv = scanner.nextLine().trim();
                    return new CreditCardPayment(card, cvv);
                case 2:
                    System.out.print("Enter PayPal email: ");
                    String email = scanner.nextLine().trim();
                    System.out.print("Enter password: ");
                    String pwd = scanner.nextLine().trim();
                    return new PayPalPayment(email, pwd);
                case 3:
                    return new CashPayment();
                default:
                    return new CashPayment();
            }
        }

        private static void viewOrders() {
            List<Order> orders = checkoutService.getOrders();
            if (orders.isEmpty()) {
                System.out.println("No orders placed yet.");
                return;
            }
            System.out.println("\n--- Order History ---");
            orders.forEach(System.out::println);
        }

        private static int readInt(int min, int max) {
            while (true) {
                try {
                    int value = scanner.nextInt();
                    if (value >= min && value <= max) {
                        return value;
                    }
                    System.out.print("Please enter a number between " + min + " and " + max + ": ");
                } catch (InputMismatchException e) {
                    System.out.print("Invalid input. Enter a number: ");
                    scanner.next(); // clear invalid token
                }
            }
        }

    }