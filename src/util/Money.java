package util;
import java.util.Locale;

// This class is created to just format every price or money in the app with the same format: "$10.00"

public final class Money {
    private Money(){}

    public static String format(double amount){
        return String.format(Locale.US, "$%.2f", amount);
    }
}
