package decorator;

import lesson.Lesson;

public class OnlineFormat extends LessonDecorator{
    public static final String NAME = "Online Format";
    public static final double PRICE = 0.00;

    public OnlineFormat (Lesson wrappedLesson){
        super(wrappedLesson, NAME, PRICE);
    }

    @Override
    public String getFormat() {
        return NAME;
    }
}
