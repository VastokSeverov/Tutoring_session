package decorator;

import lesson.Lesson;

public class ExtendedSession extends LessonDecorator{
    public static final String NAME = "Extended to 90 minutes";
    public static final double PRICE = 8.00;

    public ExtendedSession (Lesson wrappedLesson){
        super(wrappedLesson, NAME, PRICE);
    }

    @Override
    public int getDurationMinutes() {
        return wrappedLesson.getDurationMinutes() + 30;
    }
}
