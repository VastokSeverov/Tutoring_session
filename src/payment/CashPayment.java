package payment;

import util.Money;

public class CashPayment implements PaymentMethod {

    private final int billsGiven;

    public CashPayment(int billsGiven) {
        this.billsGiven = billsGiven;
    }

    @Override
    public String getName() {
        return "cash";
    }

    @Override
    public boolean pay(double amount) {
        if (billsGiven < amount) {
            System.out.println("  Sorry, " + Money.format(billsGiven) + " is not enough. The total is "
                    + Money.format(amount) + ".");
            return false;
        }
        System.out.println("  Cash received: " + Money.format(billsGiven)
                + ". Your change: " + Money.format(billsGiven - amount) + ".");
        return true;
    }
}
