package observer;

public class ScreenNotifier implements OrderObserver{

    @Override
    public void update(String message) {
        System.out.println();
        System.out.println("  [Notification] " + message);
    }

}
