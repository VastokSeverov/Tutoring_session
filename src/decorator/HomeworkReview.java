package decorator;

import lesson.Lesson;

// Homework review is free (Its like a bonus).

public class HomeworkReview extends LessonDecorator{
    public static final String NAME = "Homework Review";
    public static final double PRICE = 0.00;

    public HomeworkReview(Lesson wrappedLesson){
        super(wrappedLesson, NAME, PRICE);
    }
}
