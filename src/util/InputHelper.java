package util;

import java.util.Scanner;

public class InputHelper {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static String readLine(String prompt){
        System.out.print(prompt);
        if (!SCANNER.hasNextLine()){
            System.out.println();
            System.out.println("Goodbye");;
            System.exit(0);
        }
        return SCANNER.nextLine().trim();
    }

    public static int readInt(String prompt, int min, int max){
        while (true){
            String text = readLine(prompt);

            boolean onlyDigits = true;
            if (text.length() < 1 || text.length() > 9){
                onlyDigits = false;
            }

            for (int i = 0; i < text.length() && onlyDigits; i++) {
                char character = text.charAt(i);

                if (character < '0' || character > '9'){
                    onlyDigits = false;
                }
            }

            if (onlyDigits) {
                int number = Integer.parseInt(text);
                if (number >= min && number <= max) {
                    return number;
                }
            }
            System.out.println(" Please enter a number from " + min + " to" + max + ".");
        }
    }

    public static int choose(String title, String[] options){
        System.out.println();
        System.out.println(title);
        for (int i = 0; i < options.length; i++) {
            System.out.println(" " + (i + 1) + ". " + options[i]);
        }
        return readInt("You choice: ", 1, options.length);
    }

    public static boolean askYesNo (String question){
        return choose(question, new String[]{"Yes", "No"}) == 1;
    }
}