import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class WeddingComplex {
    public static Map<String, String> createBestCouple(Map<String, List<String>> first, Map<String, List<String>> second) {
        Map<String, String> couples = new HashMap<String, String>();
        Map<String, List<String>> combined = new HashMap<>(first);
        combined.putAll(second);
        Set<String> taken = new HashSet<>();
        for (Map.Entry<String, List<String>> entry : combined.entrySet()) {
            List<String> value = entry.getValue();
            if (!taken.contains(entry.getKey())) {
                for (String person : value) {
                    if (!taken.contains(person)) {
                        couples.put(entry.getKey(), person);
                        taken.add(person);
                        taken.add(entry.getKey());
                        break;
                    }
                }
            }

        }
        return couples;
    }
}
