import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class WeddingComplex {
    public static Map<String, String> createBestCouple(Map<String, List<String>> first, Map<String, List<String>> second) {
        Map<String, String> couples = new HashMap<String, String>();
        first = new HashMap<>(first);
        Set<String> taken = new HashSet<>();
        for (Map.Entry<String, List<String>> firstEntry : first.entrySet()) {
            List<String> value = firstEntry.getValue();
            if (!taken.contains(firstEntry.getKey())) {
                for (String person : value) {
                    if (!taken.contains(person) && second.get(person).contains(firstEntry.getKey())) {
                        couples.put(firstEntry.getKey(), person);
                        taken.add(person);
                        taken.add(firstEntry.getKey());
                        break;
                    }
                }
            }

        }
        return couples;
    }
}
