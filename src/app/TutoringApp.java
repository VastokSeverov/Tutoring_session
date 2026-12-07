package app;

import decorator.*;
import factory.*;
import lesson.*;
import observer.*;
import order.*;
import payment.*;
import receipt.*;
import util.*;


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

    // Runs the algorithm
    public void run() {
        System.out.println("------------------------------------");
        System.out.println("Welcome to Westside Tutoring Centre!");
        System.out.println("------------------------------------");

        Customer customer = askCustomerDetails();

        boolean newBooking = true;
        while (newBooking) {
            Booking booking = new Booking(customer);
            booking.addObserver(new ScreenNotifier());

            boolean anotherLesson = true;
            while (anotherLesson) {
                addLesson(booking);
                anotherLesson = InputHelper.askYesNo("Would you like another lesson?");
            }

            if (booking.isEmpty()) {
                System.out.println("Your booking is empty. Nothing to pay for.");
            } else {
                checkout(booking);
            }

            newBooking = InputHelper.askYesNo("Would you like to make another booking?");
        }

        System.out.println();
        System.out.println("Thanks for choosing Westside Tutoring Centre!");
        System.out.println("See you again!");
    }


    // Information about the user
    private Customer askCustomerDetails(){
        String name = InputHelper.readLine("Please enter your name: ");
        while (!Customer.isValidName(name)){
            name = InputHelper.readLine("Please use letters only!: ");
        }

        String phone = InputHelper.readLine("Please enter your phone number: ");
        while (!Customer.isValidNumber(phone)){
            phone = InputHelper.readLine("Please use format +998xxxxxxxxx: ");
        }
        System.out.println("Nice to meet you, " + name.trim() + "!");
        return new Customer(name, phone);
    }


    // A parameter for the user to add a lesson
    private void addLesson (Booking booking){
        int subjectChoice = InputHelper.choose("Which subject would you like to study?", LessonFactory.SUBJECT_MENU);
        SubjectLesson subject = LessonFactory.createLesson(subjectChoice);

        // Choosing the subject
        booking.notifyObservers("You chose: " + subject.getDescription() + " ("
                + Money.format(subject.getPrice()) + " per session). You will do "
                + subject.getLearningFocus() + ".");

        String startDate = askStartDate();

        // Customization
        LessonCustomizer customizer = new LessonCustomizer(subject, booking);
        if (!customise(customizer)) {
            System.out.println("This lesson has been discarded.");
            return;
        }

        // Location, applicable for only at the centre
        String location = "Video call";
        if (!"Online".equals(customizer.getCurrentLesson().getFormat())) {
            int branch = InputHelper.choose("Which branch would you like to attend?", LOCATIONS);
            location = LOCATIONS[branch - 1];
        }

        System.out.println();
        int sessions = InputHelper.readInt("How many sessions would you like (1-20)? ", 1, 20);

        booking.addItem(new BookingItem(customizer.getCurrentLesson(), startDate, location, sessions));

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


    // Proceeds when the customer finished, false when they discard the lesson
    private boolean customise (LessonCustomizer customizer){
        int optionCount = LessonCustomizer.OPTION_MENU.length;
        String[] menu = new String[optionCount + 3];

        for (int i = 0; i < optionCount; i++) {
            menu[i] = LessonCustomizer.OPTION_MENU[i];
        }
        menu[optionCount] = "Undo the last customization";
        menu[optionCount + 1] = "Finish customizing";
        menu[optionCount + 2] = "Discard the lesson";

        while (true) {
            System.out.println();
            System.out.println(customizer.summary());
            int choice = InputHelper.choose("Customise your lesson (please choose a format first):", menu);

            if (choice <= optionCount) {
                String error = customizer.applyOption(choice);
                if (error != null) {
                    System.out.println("  " + error);
                }
            } else if (choice == optionCount + 1) {
                if (!customizer.undo()) {
                    System.out.println("  There is nothing to undo.");
                }
            } else if (choice == optionCount + 2) {
                if (customizer.hasFormat()) {
                    return true;
                }
                System.out.println("  Please choose Online or At our centre before finishing.");
            } else {
                return false;
            }
        }
    }


    // Checking
    private void checkout(Booking booking){
        System.out.println();
        System.out.println("------------------------------------");
        System.out.println("YOUR BOOKING: " + booking.getBookingId() + " #############");

        for (BookingItem item : booking.getItems()){
            System.out.println(" " + item.getLesson().getDescription());
            System.out.println(" Where: " + item.getLocation() + " | Starts: " + item.getStartDate());
            System.out.println("     " + item.getSessions() + " x " + Money.format(item.getLesson().getPrice())
                    + " = " + Money.format(item.getTotal()));
        }
        System.out.println(" TOTAL: " + Money.format(booking.getTotal()));
        System.out.println("------------------------------------");

        // Subscribers the SMS only at the end of the booking, then sends the final result
        booking.addObserver(new SmsNotifier(booking.getCustomer().getPhone()));

        int choice = InputHelper.choose("What would you like to do?", new String[]{"Pay", "Cancel booking"});
        if (choice == 2){
            booking.cancel();
            return;
        }

        // Payment type and details of each
        boolean paid = false;
        while (!paid){
            int type = InputHelper.choose("How would you like to pay? ", new String[]{"Cash", "Debit Card", "Apple Pay"});
            PaymentMethod method = createPaymentMethod(type);
            paid = booking.pay(method);

            if (paid){
                new Receipt(booking, method.getName()).print();
            } else {
                System.out.println(" Please try again.");
            }
        }
    }


    // Asks the user for the payment type and proceeds
    private PaymentMethod createPaymentMethod(int type) {
        if (type == 1) {
            int cash = InputHelper.readInt("How much cash are you giving (in dollars $)?: ", 0, 10000);
            return new CashPayment(cash);
        }
        if (type == 2) {
            String card = InputHelper.readLine("Please enter the card number: ");
            while (!CardPayment.isValidCardNumber(card)) {
                card = InputHelper.readLine("Enter 16 digits, no spaces: ");
            }
            return new CardPayment(card);
        }
        return new ApplePayPayment();
    }
}
