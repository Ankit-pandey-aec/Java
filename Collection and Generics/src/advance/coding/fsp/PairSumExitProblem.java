package advance.coding.fsp;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PairSumExitProblem {
    public static void main(String[] args) {
        List<Integer> numArr = Arrays.asList(2,7,11,15);
        int target = 18;

        Set<Integer> numSet = new HashSet<>(numArr);


        for (int num : numArr) {
            int compliment = target - num;
            if (numSet.contains(compliment)){
                System.out.printf("%d %d", num, compliment);
                return;
            }
        }
        System.out.println("no such number exists");
    }
}


