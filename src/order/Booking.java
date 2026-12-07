package order;
import observer.OrderObserver;
import payment.PaymentMethod;
import util.Money;

import java.util.ArrayList;
import java.util.List;

public class Booking {
    private final String bookingId;
    private final Customer customer;
    private final List<BookingItem> items = new ArrayList<>();
    private final List<OrderObserver> observers = new ArrayList<>();

    public Booking(Customer customer) {
        this.customer = customer;
        // SINGLETON: every booking takes it's number from the one shared generator
        this.bookingId = BookingNumberGenerator.getInstance().nextBookingId();
    }

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(String message) {
        // One variable type (OrderObserver), different objects -> each runs its OWN update()
        for (OrderObserver observer : observers) {
            observer.update(message);
        }
    }

    public void addItem(BookingItem item) {
        items.add(item);
        notifyObservers(item.getLesson().getDescription() + " added to your booking. Booking total: "
                + Money.format(getTotal()));
    }

    public double getTotal() {
        double total = 0;
        for (BookingItem item : items) {
            total += item.getTotal();
        }
        return total;
    }

    /** Works with ANY payment method: cash, card or Apple Pay (it only knows the interface). */
    public boolean pay(PaymentMethod paymentMethod) {
        boolean paid = paymentMethod.pay(getTotal());
        if (paid) {
            notifyObservers("Booking " + bookingId + " is confirmed and paid by " + paymentMethod.getName()
                    + ". Thank you, " + customer.getName() + "!");
        }
        return paid;
    }

    public void cancel() {
        notifyObservers("Booking " + bookingId + " has been cancelled. You have not been charged.");
    }

    public String getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<BookingItem> getItems() {
        return items;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
