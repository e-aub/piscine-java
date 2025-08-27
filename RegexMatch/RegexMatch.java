import java.util.regex.Pattern;
import java.util.regex.Matcher;


public class RegexMatch {
    public static boolean containsOnlyAlpha(String s) {
        return Pattern.matches("\\p{Alpha}+", s);
    }
    
    public static boolean startWithLetterAndEndWithNumber(String s) {
        return Pattern.matches("^\\p{Alpha}.*\\p{Digit}+", s);
    }
    
    public static boolean containsAtLeast3SuccessiveA(String s) {
        Pattern regex = Pattern.compile("A{3,}");
        Matcher matcher = regex.matcher(s);
        return matcher.find();
    }
}
