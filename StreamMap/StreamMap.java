import java.util.stream.Stream;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;;

public class StreamMap {
    public static Integer sumOfStringLength(Stream<String> s) {
        return s.map(String::length).reduce(0, Integer::sum);
    }

    public static List<String> upperCaseAllString(Stream<String> s) {
        return s.map(String::toUpperCase).collect(Collectors.toList());
    }
    
    public static Set<Integer> uniqIntValuesGreaterThan42(Stream<Double> s) {
        return s.filter(val -> val > 42).map(v -> v.intValue()).collect(Collectors.toSet());
    }
}