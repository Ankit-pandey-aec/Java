package in.kgcoding.LambdaAndStream;

import java.util.List;

public class EvenFilter {
    public static void main(String[] args) {
        List<Integer> numList = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        numList.stream()
                .filter(num -> num % 2 == 1)
                .forEach(num -> System.out.printf("%d ", num));
    }
}
