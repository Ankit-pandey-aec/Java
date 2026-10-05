package in.kgcoding.LambdaAndStream.Challenge115;

import java.util.List;
import java.util.Optional;

public class StringParsing {
    public static void main(String[] args) {
        List<String> numStrList = List.of("10","2", "3", "4", "5");

        numStrList.stream()
                .map(Integer::parseInt)
                .map(n -> Math.pow(n , 2))
                .reduce(Double::sum)
               .ifPresent(System.out::println);
    }
}
