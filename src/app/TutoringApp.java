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
    public void run(){
        System.out.println("Welcome to Westside Tutoring Center!");
        System.out.println("------------------------------------");

        System.out.println();
        System.out.println("Thanks for choosing Westside Tutoring Center");
        System.out.println("See you again!");
    }
}
