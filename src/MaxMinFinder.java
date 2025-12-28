import java.util.Arrays;
import java.util.Optional;
public class MaxMinFinder<T extends Comparable<T>> {
    private T a;
    private T b;
    private T c;
    public MaxMinFinder(T a, T b, T c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
    public static <T extends Comparable<T>> T testMaximum(T a, T b, T c) {
        T max = a;
        if (b.compareTo(max) > 0) {
            max = b;
        }
        if (c.compareTo(max) > 0) {
            max = c;
        }
        return max;
    }
    public T testMaximum() {
        return testMaximum(a, b, c);
    }
    @SafeVarargs
    public static <T extends Comparable<T>> Optional<T> testMaximum(T... values) {
        if (values == null || values.length == 0) {
            return Optional.empty();
        }
        Arrays.sort(values);
        return Optional.of(values[values.length - 1]);
    }
    public static <T extends Comparable<T>> void printMax(T max) {
        System.out.println("Maximum value is: " + max);
    }
}
