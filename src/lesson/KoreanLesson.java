package lesson;

public class KoreanLesson extends SubjectLesson {

    public KoreanLesson() {
        super("Korean", 17.99);
    }

    @Override
    public String getLearningFocus() {
        return "Hangul, everyday conversation and TOPIK preparation";
    }
}

