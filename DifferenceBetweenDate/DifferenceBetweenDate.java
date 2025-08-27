
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;

public class DifferenceBetweenDate {

    public static Duration durationBetweenTime(LocalTime localTime1, LocalTime localTime2) {
        // Duration duration = 
        // long hours = duration.toHours();
        // long minutes = duration.toMinutes() % 60;
        // long seconds = duration.toSeconds() % 60;
        // return String.format("%dH%dM%dS", hours, minutes, seconds);
        return Duration.between(localTime1, localTime2);
    }

    public static Period periodBetweenDate(LocalDate date1, LocalDate date2) {
        return Period.between(date1, date2);
    }

    public static Long numberOfHoursBetweenDateTime(LocalDateTime dateTime1, LocalDateTime dateTime2) {
        return java.time.temporal.ChronoUnit.HOURS.between(dateTime1, dateTime2);
    }

}