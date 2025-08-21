import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;


public class SortList {

    public static List<Integer> sort(List<Integer> list) {
        List<Integer> sorted = new ArrayList<>(list);
        sorted.sort(new Comparator<Integer>(){
            @Override
            public int compare(Integer a, Integer b){
                return a - b;
            }
        });
        return sorted;
    }

    public static List<Integer> sortReverse(List<Integer> list) {
        List<Integer> sorted = new ArrayList<>(list);

        sorted.sort(new Comparator<Integer>(){
            @Override
            public int compare(Integer a, Integer b){
                return b - a;
            }
        });
        return sorted;
    }
}