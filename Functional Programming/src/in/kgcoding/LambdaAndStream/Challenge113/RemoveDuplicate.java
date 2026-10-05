package in.kgcoding.LambdaAndStream.Challenge113;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class RemoveDuplicate {
    public static void main(String[] args) {
        int[] numArr = {1, 2, 3, 1, 2, 4, 5, 6, 6, 7};
        List<Integer> numList = Arrays.stream(numArr)
                .distinct()
                .boxed()
                .toList();
        System.out.println("Source : " + Arrays.toString(numArr));
        System.out.println("Modified : " + numList);
    }

}
