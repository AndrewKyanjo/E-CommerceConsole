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


    }