package lesson;

public interface Lesson {
    String getDescription();
    double getPrice();
    int getDurationMinutes();
    String getFormat();
    boolean hasOption(String optionName);
}
