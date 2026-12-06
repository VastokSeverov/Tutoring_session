package observer;

public class SmsNotifier implements OrderObserver {

    private final String phoneNumber;

    public SmsNotifier(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void update(String message) {
        System.out.println("  [SMS to " + phoneNumber + "] " + message);
    }
}
