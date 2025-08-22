import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.Map;
import java.util.Optional;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;



public class StreamCollect {
    public static Map<Character, List<String>> mapByFirstLetter(Stream<String> s) {
        return s.filter(str -> !str.isEmpty()).collect(Collectors.groupingBy(str -> Character.toUpperCase(((String)str).charAt(0))));
    }

    public static Map<Integer, Optional<Integer>> getMaxByModulo4(Stream<Integer> s) {
        return s.collect(Collectors.groupingBy(n -> n % 4, Collectors.maxBy(Integer::compareTo)));
    }

    public static String orderAndConcatWithSharp(Stream<String> s) {
        return "{" + String.join(" # ", s.sorted().collect(Collectors.toList())) + "}";
    }
}