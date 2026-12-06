package app;

import decorator.*;
import factory.*;
import lesson.*;
import observer.*;
import order.*;
import payment.*;
import receipt.*;
import util.*;

import javax.smartcardio.Card;
import java.beans.Customizer;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.Locale;


public class TutoringApp {

    // To add branches for centre option
    private static final String[] LOCATIONS = {
            "Chilonzor branch",
            "Yunosobod branch",
            "Mirzo Ulug'bek branch"
    };

    public void run(){

        System.out.println("Welcome to Westside Tutoring Center!");
        System.out.println("------------------------------------");



        System.out.println();
        System.out.println("Thanks for choosing Westside Tutoring Center");
        System.out.println("See you again!");
    }

    // Asks when to start the selected course from the time user opened the app
    private String askStartDate(){
        LocalDate today = LocalDate.now();
        LocalDate[] dates = {
                today.plusDays(1),
                today.with(TemporalAdjusters.next(DayOfWeek.MONDAY)),
                today.plusWeeks(1)
        };

        DateTimeFormatter format = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.ENGLISH);
        String[] options = {
                "Tomorrow (" + dates[0].format(format) + ")",
                "Next Monday (" + dates[1].format(format) + ")",
                "Next Week (" + dates[2].format(format) + ")",
        };

        int choice = InputHelper.choose("When would you like to start your course?", options);
        return dates[choice-1].format(format);
    }

    // Asks the user for the payment type and proceeds
    private PaymentMethod createPaymentMethod(int type){
        if (type == 1){
            int cash = InputHelper.readInt("How much cash are you giving (In dollars $)?: ", 0,10000);
        }
        if (type == 2){
            String card = InputHelper.readLine("Please enter the card number: ");
            while (CardPayment.isValidCardNumber(card)){
                card = InputHelper.readLine("Enter 16 number with no spaces: ");
            }
            return new CardPayment(card);
        }
        return new ApplePayPayment();
    }


}
