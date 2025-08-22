import java.util.HashSet;
// import java.util.Iterator;
import java.util.Set;

public class SetOperations {
    // public static Set<Integer> union(Set<Integer> set1, Set<Integer> set2) {
    //     Set<Integer> set = new HashSet<Integer>();
    //     Iterator<Integer> it = set1.stream().iterator();

    //     while(it.hasNext()){
    //         set.add(it.next());
    //     }

    //     it = set2.stream().iterator();

    //     while(it.hasNext()){
    //         set.add(it.next());
    //     }

    //     return set;
    // }

    // public static Set<Integer> intersection(Set<Integer> set1, Set<Integer> set2) {
    //     if (set1.size() < set2.size()){
    //         Set<Integer> tmp = set1;
    //         set1 = set2;
    //         set2 = tmp;
    //     }

    //     Set<Integer> res = new HashSet<Integer>();

    //     Iterator<Integer> iter = set1.stream().iterator();

    //     while (iter.hasNext()) {
    //         Integer curr = iter.next();
    //         if (set2.contains(curr)){
    //             res.add(curr);
    //         }
    //     }

    //     return res;
    // }


    public static Set<Integer> union(Set<Integer> set1, Set<Integer> set2) {
        Set<Integer> union = new HashSet<Integer>(set1);
        union.addAll(set2);
        return union;
    }

    public static Set<Integer> intersection(Set<Integer> set1, Set<Integer> set2) {
        Set<Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        return intersection;
    }
}