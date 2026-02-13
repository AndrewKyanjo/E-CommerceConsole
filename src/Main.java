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

        private static void addToCart() {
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

        private static void viewCart() {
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


    }