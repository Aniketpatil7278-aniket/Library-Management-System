package util;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DateUtil {

    // Today's Date
    public static LocalDate today() {

        return LocalDate.now();
    }

    // Due Date
    public static LocalDate calculateDueDate(int days) {

        return LocalDate.now().plusDays(days);
    }

    // Days Between Two Dates
    public static long daysBetween(LocalDate start,
                                   LocalDate end) {

        return ChronoUnit.DAYS.between(start, end);
    }

    // Check Overdue

    public static boolean isOverDue(LocalDate dueDate) {

        return LocalDate.now().isAfter(dueDate);
    }

    // Calculate Fine
    // ₹10 per day

    public static double calculateFine(LocalDate dueDate,
                                       LocalDate returnDate) {

        if (returnDate == null) {

            return 0;
        }

        if (!returnDate.isAfter(dueDate)) {

            return 0;
        }

        long lateDays =
                ChronoUnit.DAYS.between(dueDate, returnDate);

        return lateDays * 10;
    }
}