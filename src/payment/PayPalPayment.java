package payment;

import java.math.BigDecimal;

public class PayPalPayment implements PaymentMethod {
    private final String email;
    private final String password;

    public PayPalPayment(String email, String password) {
        this.email = email;
        this.password = password;
    }

    @Override
    public boolean processPayment(BigDecimal amount) {
        // Mock authentication: email contains '@', password not empty
        if (email == null || !email.contains("@")) {
            System.out.println("Invalid PayPal email.");
            return false;
        }
        if (password == null || password.isEmpty()) {
            System.out.println("Password cannot be empty.");
            return false;
        }
        System.out.println("Processing PayPal payment of $" + amount + "... Approved.");
        return true;
    }

    @Override
    public String getDescription() {
        return "PayPal (" + email + ")";
    }
}