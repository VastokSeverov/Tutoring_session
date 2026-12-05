package decorator;

import lesson.Lesson;

public class StudyMaterials extends LessonDecorator{
    public static final String NAME = "Study Materials";
    public static final double PRICE = 4.00;

    public StudyMaterials (Lesson wrappedLesson){
        super (wrappedLesson, NAME, PRICE);
    }
}
