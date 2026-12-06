package decorator;

import lesson.Lesson;

public class SessionRecording extends LessonDecorator{
    public static final String NAME = "Session Recording";
    public static final double PRICE = 2.00;

    public SessionRecording (Lesson wrappedLesson){
        super(wrappedLesson, NAME, PRICE);
    }
}
