package payment;

import util.Money;

public class ApplePayPayment implements PaymentMethod {

    @Override
    public String getName() {
        return "Apple Pay";
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("  Confirm " + Money.format(amount) + " with Face ID... Confirmed.");
        return true;
    }
}
