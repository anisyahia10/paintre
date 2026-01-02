package filter;

class Leq implements Predicate {
    private final int value;

    public Leq(int value) {
        this.value = value;
    }

    @Override
    public boolean test(int value) {
        return value <= this.value;
    }
}