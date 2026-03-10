/**
 *  Java program to demonstrate different time zones in Calendar class.
 */

package com.mycalendar;

import java.util.Calendar;
import java.util.TimeZone;

/**
 *  Main class.
 */
public class Main {

    // Entry point for JVM.
    public static void main(String[] args) {

        // Creating Calendar instance.
        Calendar myCalendar = Calendar.getInstance();

        // Showing current time zone.
        System.out.println("The current time: " + myCalendar.getTimeZone());

        // Creating different time zones.
        TimeZone tm1 = TimeZone.getTimeZone("Europe/Berlin");
        TimeZone tm2 = TimeZone.getTimeZone("Europe/London");
        TimeZone tm3 = TimeZone.getTimeZone("Asia/Singapore");
        TimeZone tm4 = TimeZone.getTimeZone("Europe/Lisabon");

        // Changing time zone to London.
        myCalendar.setTimeZone(tm2);

        // Printing new time zone.
        System.out.println(myCalendar.getTimeZone());

        // Changing time zone to Singapore.
        myCalendar.setTimeZone(tm3);

        // Printing new time zone.
        System.out.println(myCalendar.getTimeZone());

        // Changing time zone to Singapore.
        myCalendar.setTimeZone(tm4);

        // Printing new time zone.
        System.out.println(myCalendar.getTimeZone());

        // Setting local time zone.
        myCalendar.setTimeZone(tm1);

        // Printing new time zone.
        System.out.println(myCalendar.getTimeZone());

    }
}