package payment;

import java.math.BigDecimal;

public class CreditCardPayment implements PaymentMethod {
    private final String cardNumber;
    private final String cvv;

    public CreditCardPayment(String cardNumber, String cvv) {
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }

    @Override
    public boolean processPayment(BigDecimal amount) {
        // Mock validation: card number length 16, cvv 3 digits
        if (cardNumber == null || cardNumber.replaceAll("\\s", "").length() != 16) {
            System.out.println("Invalid card number.");
            return false;
        }
        if (cvv == null || cvv.length() != 3) {
            System.out.println("Invalid CVV.");
            return false;
        }
        System.out.println("Processing credit card payment of $" + amount + "... Approved.");
        return true;
    }

    @Override
    public String getDescription() {
        return "Credit Card (ending " + cardNumber.substring(cardNumber.length() - 4) + ")";
    }
}