import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class WeddingComplex {

    public class pair {
        String person;
        int rank;
    }

    public static Map<String, String> createBestCouple(Map<String, List<String>> first,
            Map<String, List<String>> second) {
        Map<String, Map<String, Integer>> womenRank = new HashMap<String, Map<String, Integer>>();
        Map<String, String> coupled = new HashMap<>();
        Map<String, String> womenMarriedTo = new HashMap<>();
        List<String> freeMen = new ArrayList<>(first.keySet());
        Map<String, Integer> proposalIndex = new HashMap<>();
        for (String man : freeMen) {
            proposalIndex.put(man, 0);
        }

        for (Map.Entry<String, List<String>> entry : second.entrySet()) {
            womenRank.put(entry.getKey(), IntStream.range(0, entry.getValue().size()).boxed()
                    .collect(Collectors.toMap(i -> entry.getValue().get(i), i -> i)));
        }

        while (!freeMen.isEmpty()) {
            String man = freeMen.get(0);
            List<String> women = first.get(man);
            int i = proposalIndex.get(man);
            String woman = women.get(i);
            proposalIndex.put(man, i + 1);
            if (!womenMarriedTo.containsKey(woman)) {
                womenMarriedTo.put(woman, man);
                coupled.put(man, woman);
                freeMen.remove(0);
            } else {
                if (womenRank.get(woman).get(womenMarriedTo.get(woman)) > womenRank.get(woman).get(man)) {
                    String dumpedMan = womenMarriedTo.get(woman);
                    freeMen.add(dumpedMan);
                    coupled.remove(dumpedMan);
                    freeMen.remove(0);
                    womenMarriedTo.put(woman, man);
                    coupled.put(man, woman);
                }
            }
        }

        return coupled;

    }

}
