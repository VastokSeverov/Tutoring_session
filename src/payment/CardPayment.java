package payment;

import util.Money;

public class CardPayment implements PaymentMethod {

    private final String lastFourDigits;

    public CardPayment(String cardNumber) {
        this.lastFourDigits = cardNumber.substring(cardNumber.length() - 4);
    }

    public static boolean isValidCardNumber(String cardNumber) {
        return cardNumber.matches("\\d{16}");
    }

    @Override
    public String getName() {
        return "card ending in " + lastFourDigits;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("  Charging " + Money.format(amount) + " to the " + getName() + "...");
        return true;
    }
}
