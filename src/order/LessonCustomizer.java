package order;
import decorator.CentreFormat;
import decorator.ExtendedSession;
import decorator.HomeworkReview;
import decorator.LessonDecorator;
import decorator.OnlineFormat;
import decorator.SessionRecording;
import decorator.StudyMaterials;
import lesson.Lesson;
import util.Money;

import java.util.ArrayDeque;
import java.util.Deque;



public class LessonCustomizer {

    public static final String[] OPTION_MENU = {
            OnlineFormat.NAME + " (free)",
            CentreFormat.NAME + " (+" + Money.format(CentreFormat.PRICE) + ")",
            ExtendedSession.NAME + " (+" + Money.format(ExtendedSession.PRICE) + " per session)",
            StudyMaterials.NAME + " (+" + Money.format(StudyMaterials.PRICE) + ")",
            HomeworkReview.NAME + " (free)",
            SessionRecording.NAME + " (+" + Money.format(SessionRecording.PRICE) + ", online only)"
    };


    private Lesson currentLesson;
    private final Deque<Lesson> history = new ArrayDeque<>();
    private final Booking booking;

    public LessonCustomizer(Lesson startingLesson, Booking booking) {
        this.currentLesson = startingLesson;
        this.booking = booking;
    }

    public Lesson getCurrentLesson() {
        return currentLesson;
    }

    public boolean hasFormat() {
        return currentLesson.getFormat() != null;
    }


    public String applyOption(int choice) {
        Lesson newLesson;

        switch (choice) {
            case 1:
                if (hasFormat()) {
                    return formatAlreadyChosen();
                }
                newLesson = new OnlineFormat(currentLesson);
                break;
            case 2:
                if (hasFormat()) {
                    return formatAlreadyChosen();
                }
                newLesson = new CentreFormat(currentLesson);
                break;
            case 3:
                newLesson = new ExtendedSession(currentLesson);
                break;
            case 4:
                newLesson = new StudyMaterials(currentLesson);
                break;
            case 5:
                newLesson = new HomeworkReview(currentLesson);
                break;
            default:
                if (!OnlineFormat.NAME.equals(currentLesson.getFormat())) {
                    return "Session recording is only available for online lessons.";
                }
                newLesson = new SessionRecording(currentLesson);
        }

        String name = ((LessonDecorator) newLesson).getOptionName();
        if (currentLesson.hasOption(name)) {
            return "\"" + name + "\" has already been added.";
        }

        history.push(currentLesson);
        currentLesson = newLesson;
        booking.notifyObservers("\"" + name + "\" added. " + summary());
        return null;
    }

    public boolean undo() {
        if (history.isEmpty()) {
            return false;
        }
        String removed = ((LessonDecorator) currentLesson).getOptionName();
        currentLesson = history.pop();
        booking.notifyObservers("\"" + removed + "\" removed. " + summary());
        return true;
    }

    public String summary() {
        return "Current lesson: " + currentLesson.getDescription()
                + " | " + currentLesson.getDurationMinutes() + " min | "
                + Money.format(currentLesson.getPrice()) + " per session";
    }

    private String formatAlreadyChosen() {
        return "You have already chosen \"" + currentLesson.getFormat()
                + "\". Please undo it first if you want to change the format.";
    }


}
