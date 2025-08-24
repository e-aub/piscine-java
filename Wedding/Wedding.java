import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Wedding {
    public static Map<String, String> createCouple(Set<String> first, Set<String> second) {
        List<String> fir = new ArrayList<>(first);
        List<String> sec = new ArrayList<>(second);
        return IntStream.range(0, Math.min(first.size(), second.size())).boxed().collect(Collectors.toMap(fir::get, sec::get));
    }
}