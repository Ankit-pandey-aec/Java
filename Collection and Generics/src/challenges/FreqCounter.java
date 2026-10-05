package challenges;


import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class FreqCounter {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10,5,2,4,5,2,8,2,10);
        int count = Collections.frequency(list,8);
        System.out.printf("The particular element is repeated %d times.",count);
    }
}
