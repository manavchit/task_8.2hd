package web.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class DateUtilityService {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static String getDateBefore(String dateStr, int days) {
        if (days < 0) {
            throw new IllegalArgumentException("Days must be non-negative.");
        }
        LocalDate date = LocalDate.parse(dateStr, FORMATTER);
        return date.minusDays(days).format(FORMATTER);
    }

    public static String getDateAfter(String dateStr, int days) {
        if (days < 0) {
            throw new IllegalArgumentException("Days must be non-negative.");
        }
        LocalDate date = LocalDate.parse(dateStr, FORMATTER);
        return date.plusDays(days).format(FORMATTER);
    }

    public static LocalDate parseDate(String dateStr) {
        return LocalDate.parse(dateStr, FORMATTER);
    }

    public static boolean isBeforeDate(LocalDate date, LocalDate reference) {
        return date.isBefore(reference);
    }

    public static boolean isBeforeCurrentDate(LocalDate date) {
        return date.isBefore(LocalDate.now());
    }

    public static long calculateDaysBetween(LocalDate start, LocalDate end) {
        return ChronoUnit.DAYS.between(start, end);
    }
}