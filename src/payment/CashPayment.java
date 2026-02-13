package payment;

import java.math.BigDecimal;

public class CashPayment implements PaymentMethod {
    @Override
    public boolean processPayment(BigDecimal amount) {
        System.out.println("Cash payment of $" + amount + " recorded. Please pay at store.");
        return true; // always succeeds in simulation
    }

    @Override
    public String getDescription() {
        return "Cash on pickup";
    }
}