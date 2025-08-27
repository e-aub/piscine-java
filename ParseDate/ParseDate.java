import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class ParseDate {

    public static LocalDateTime parseIsoFormat(String stringDate) {
        return stringDate != null ? LocalDateTime.parse(stringDate) : null;
    }

    public static LocalDate parseFullTextFormat(String stringDate) {
        //lundi 25 avril 2022
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("EEEE dd MMMM yyyy", Locale.FRENCH);
        return stringDate != null ? LocalDate.parse(stringDate, fmt) : null;
    }

    public static LocalTime parseTimeFormat(String stringDate) {
        // 09 heures du soir, 07 minutes et 23 secondes
        if (stringDate == null){
            return null;
        }
        stringDate = stringDate.replace("heures du soir,", "PM").replace("heures du matin", "AM");
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("hh a mm 'minutes et' ss 'secondes'", Locale.FRENCH);
        return LocalTime.parse(stringDate, fmt);
    }

}