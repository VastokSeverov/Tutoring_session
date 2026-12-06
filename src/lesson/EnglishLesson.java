package lesson;

public class EnglishLesson extends SubjectLesson {

    public EnglishLesson() {
        super("English", 19.99);
    }

    @Override
    public String getLearningFocus() {
        return "speaking, writing and IELTS-style tasks";
    }
}
