package order;

public class BookingNumberGenerator {
    private static BookingNumberGenerator instance;
    private int lastNumber = 1000;
    private BookingNumberGenerator() {
    }

    public static BookingNumberGenerator getInstance() {
        if (instance == null) {
            instance = new BookingNumberGenerator();   // happens only once
        }
        return instance;
    }

    public String nextBookingId() {
        lastNumber++;
        return "TUT-" + lastNumber;
    }

}
