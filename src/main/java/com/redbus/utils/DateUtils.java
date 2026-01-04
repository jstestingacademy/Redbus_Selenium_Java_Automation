package com.redbus.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;

/**
 * Utility class for handling dates in tests.
 * Provides formatting, parsing, and relative date calculations.
 */
public class DateUtils {

    // Default format used in Red Bus (dd-MM-yyyy)
    private static final String DEFAULT_FORMAT = "dd-MM-yyyy";

    // Get today's date in dd-MM-yyyy format
    public static String getToday() {
        return LocalDate.now().format(DateTimeFormatter.ofPattern(DEFAULT_FORMAT));
    }

    // Get tomorrow's date in dd-MM-yyyy format
    public static String getTomorrow() {
        return LocalDate.now().plusDays(1).format(DateTimeFormatter.ofPattern(DEFAULT_FORMAT));
    }

    // Get date after N days from today
    public static String getFutureDate(int daysAhead) {
        return LocalDate.now().plusDays(daysAhead).format(DateTimeFormatter.ofPattern(DEFAULT_FORMAT));
    }

    // Get date before N days from today
    public static String getPastDate(int daysAgo) {
        return LocalDate.now().minusDays(daysAgo).format(DateTimeFormatter.ofPattern(DEFAULT_FORMAT));
    }

    // Format a given LocalDate to string
    public static String format(LocalDate date, String pattern) {
        return date.format(DateTimeFormatter.ofPattern(pattern));
    }

    // Parse string to Date object
    public static Date parse(String dateStr, String pattern) {
        try {
            return new SimpleDateFormat(pattern).parse(dateStr);
        } catch (ParseException e) {
            throw new RuntimeException("Invalid date string: " + dateStr, e);
        }
    }

    // Add days to a given Date
    public static Date addDays(Date date, int days) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.DAY_OF_MONTH, days);
        return cal.getTime();
    }

    // Convert Date to string in given format
    public static String format(Date date, String pattern) {
        return new SimpleDateFormat(pattern).format(date);
    }

    // Get current timestamp for logging
    public static String getTimestamp() {
        return new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
    }
}