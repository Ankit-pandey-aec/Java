package advance.coding.fsp;/* Leader Elements Problem
 An element is leader if all elements to its right are smaller.
Input
16 17 4 3 5 2
Output
17 5 2 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class LeaderNumberProblem {
    public static void main(String[] args) {
        List<Integer> numArr = Arrays.asList(16, 17, 4, 3, 5, 2);
        System.out.println(leaderNumber(numArr));
    }

    public static List<Integer> leaderNumber(List<Integer> numArr) {
        List<Integer> newArr = new ArrayList<>();
        if (numArr == null || numArr.isEmpty()) {
            return newArr;
        }


        int currentMax = numArr.getLast();
        newArr.add(currentMax);

        for (int i = numArr.size() - 2; i >= 0; i--) {
            if (numArr.get(i) > currentMax) {
                currentMax = numArr.get(i);
                newArr.add(currentMax);
            }
        }

        Collections.reverse(newArr);
        return newArr;
    }
}
