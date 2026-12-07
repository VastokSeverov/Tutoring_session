package order;
import lesson.Lesson;


public class BookingItem {
    private final Lesson lesson;
    private final String startDate;
    private final String location;
    private final int sessions;

    public BookingItem(Lesson lesson, String startDate, String location, int sessions) {
        this.lesson = lesson;
        this.startDate = startDate;
        this.location = location;
        this.sessions = sessions;
    }


    public Lesson getLesson() {
        return lesson;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getLocation() {
        return location;
    }

    public int getSessions() {
        return sessions;
    }

    public double getTotal() {
        // getPrice() goes through every add-on layer; we don't care how many there are
        return lesson.getPrice() * sessions;
    }

}
