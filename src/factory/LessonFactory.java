package factory;

import lesson.*;

public class LessonFactory {
    public static final String[] SUBJECT_MENU = {
            "English - $19.99 per session",
            "Math    - $25.99 per session",
            "Korean  - $17.99 per session"
    };

    public static SubjectLesson createLesson (int menuChoice){
        if (menuChoice == 1){
            return new EnglishLesson();
        } else if (menuChoice == 2){
            return new MathLesson();
        } else {
            return new KoreanLesson();
        }
    }

}
