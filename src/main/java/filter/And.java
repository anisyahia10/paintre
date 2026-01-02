package filter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class And implements Predicate {
    private final List<Predicate> predicates = new ArrayList<>();

    public And(Predicate... predicates) {
        this.predicates.addAll(Arrays.stream(predicates).toList());
    }

    @Override
    public boolean test(int value) {
        // Use stream.allMatch for efficient combination of predicates
        return predicates.stream().allMatch(p -> p.test(value));
    }
}