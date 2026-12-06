package payment;
public interface PaymentMethod {

    String getName();

    boolean pay(double amount);
}
