package decorator;

import lesson.Lesson;

public class CentreFormat extends LessonDecorator{
    public static final String NAME = "At our centre";
    public static final double PRICE = 3.00;

    public CentreFormat (Lesson wrappedLesson){
        super(wrappedLesson, NAME, PRICE);
    }

    @Override
    public String getFormat() {
        return NAME;
    }
}
