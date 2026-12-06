package lesson;

public class EnglishLesson extends SubjectLesson {

    public EnglishLesson() {
        super("English", 18.00);
    }

    @Override
    public String getLearningFocus() {
        return "speaking, writing and IELTS-style tasks";
    }
}
