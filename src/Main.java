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
    public static void main(String[] args) {}


}