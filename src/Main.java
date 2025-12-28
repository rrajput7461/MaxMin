import java.util.Optional;
public class Main {
    public static void main(String[] args) {
        Integer maxInt1 = MaxMinFinder.testMaximum(30, 20, 10);
        MaxMinFinder.printMax(maxInt1);
        Integer maxInt2 = MaxMinFinder.testMaximum(10, 30, 20);
        MaxMinFinder.printMax(maxInt2);
        Integer maxInt3 = MaxMinFinder.testMaximum(10, 20, 30);
        MaxMinFinder.printMax(maxInt3);
        Float maxFloat1 = MaxMinFinder.testMaximum(3.5f, 2.1f, 1.9f);
        MaxMinFinder.printMax(maxFloat1);
        Float maxFloat2 = MaxMinFinder.testMaximum(1.1f, 3.9f, 2.5f);
        MaxMinFinder.printMax(maxFloat2);
        Float maxFloat3 = MaxMinFinder.testMaximum(1.1f, 2.5f, 3.9f);
        MaxMinFinder.printMax(maxFloat3);
        String maxString1 = MaxMinFinder.testMaximum("Peach", "Apple", "Banana");
        MaxMinFinder.printMax(maxString1);
        String maxString2 = MaxMinFinder.testMaximum("Apple", "Peach", "Banana");
        MaxMinFinder.printMax(maxString2);
        String maxString3 = MaxMinFinder.testMaximum("Apple", "Banana", "Peach");
        MaxMinFinder.printMax(maxString3);
        MaxMinFinder<Integer> intFinder =
                new MaxMinFinder<>(40, 20, 30);
        MaxMinFinder.printMax(intFinder.testMaximum());
        Optional<Integer> maxFromMany =
                MaxMinFinder.testMaximum(10, 40, 20, 60, 50);
        maxFromMany.ifPresent(MaxMinFinder::printMax);
    }
}
