package filter;

class Odd implements Predicate {
    @Override
    public boolean test(int value) {
        return value % 2 == 1;
    }
}