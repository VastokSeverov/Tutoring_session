package receipt;

import order.Booking;
import order.BookingItem;
import util.Money;

public class Receipt implements Printable {

    private final Booking booking;
    private final String paidBy;

    public Receipt(Booking booking, String paidBy) {
        this.booking = booking;
        this.paidBy = paidBy;
    }

    @Override
    public void print() {
        System.out.println();
        System.out.println("==================================================");
        System.out.println("  BrightMind Tutoring Centre - RECEIPT " + booking.getBookingId());
        System.out.println("==================================================");
        System.out.println("  Customer: " + booking.getCustomer().getName()
                + " (" + booking.getCustomer().getPhone() + ")");
        System.out.println("--------------------------------------------------");
        for (BookingItem item : booking.getItems()) {
            System.out.println("  " + item.getLesson().getDescription());
            System.out.println("     Where: " + item.getLocation() + " | Starts: " + item.getStartDate());
            System.out.println("     " + item.getLesson().getDurationMinutes() + " min | "
                    + Money.format(item.getLesson().getPrice()) + " x " + item.getSessions()
                    + " = " + Money.format(item.getTotal()));
        }
        System.out.println("--------------------------------------------------");
        System.out.println("  TOTAL PAID: " + Money.format(booking.getTotal()) + " (" + paidBy + ")");
        System.out.println("==================================================");
    }
}
