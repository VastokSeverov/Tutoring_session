package decorator;

import lesson.Lesson;

public abstract class LessonDecorator implements Lesson {
    protected final Lesson wrappedLesson;
    private final String optionName;
    private final double extraPrice;

    protected LessonDecorator (Lesson wrappedLesson, String optionName, double extraPrice){
        this.wrappedLesson = wrappedLesson;
        this.optionName = optionName;
        this.extraPrice = extraPrice;
    }

    public String getOptionName(){
        return optionName;
    }

    @Override
    public String getDescription() {
        return wrappedLesson.getDescription() + " + " + optionName;
    }

    @Override
    public double getPrice() {
        return wrappedLesson.getPrice() + extraPrice;
    }

    @Override
    public int getDurationMinutes() {
        return wrappedLesson.getDurationMinutes();
    }

    @Override
    public String getFormat() {
        return wrappedLesson.getFormat();
    }

    @Override
    public boolean hasOption(String name) {
        return optionName.equals(name) || wrappedLesson.hasOption(name);
    }
}
