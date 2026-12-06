package lesson;

public abstract class SubjectLesson implements Lesson{
    private final String subjectName;
    private final double price;

    protected SubjectLesson(String subjectName, double price) {
        this.subjectName = subjectName;
        this.price = price;
    }

    public abstract String getLearningFocus();

    @Override
    public String getDescription() {
        return subjectName + " lesson";
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public int getDurationMinutes() {
        return 60;
    }

    @Override
    public String getFormat() {
        return null;
    }

    @Override
    public boolean hasOption(String optionName) {
        return false;
    }
}
