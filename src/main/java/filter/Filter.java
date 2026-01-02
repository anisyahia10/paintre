package filter;

import java.util.ArrayList;
import java.util.List;


public class Filter {
    private final Predicate predicate;

    public Filter(Predicate predicate) {
        this.predicate = predicate;
    }

    public List<Integer> apply(List<Integer> list) {
        return filter(predicate, list);
    }

    public static List<Integer> filter(Predicate predicate, List<Integer> list) {
        List<Integer> result = new ArrayList<>();
        for (int i : list) {
            if (predicate.test(i)) {
                result.add(i);
            }
        }
        return result;
    }
}