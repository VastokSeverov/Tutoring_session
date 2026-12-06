package lesson;

public class MathLesson extends SubjectLesson {

    public MathLesson() {
        super("Math", 25.99);
    }

    @Override
    public String getLearningFocus() {
        return "algebra, geometry and exam-style problems";
    }
}