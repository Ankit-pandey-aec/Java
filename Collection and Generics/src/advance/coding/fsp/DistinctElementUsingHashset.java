package advance.coding.fsp;

import java.util.HashSet;
import java.util.Set;

public class DistinctElementUsingHashset {
    public static void main(String[] args) {
        int[] numArr = {1,2,2,3,4,4,5,8};
        Set<Integer> numSet = new HashSet<>();
        for (int i : numArr) {
            numSet.add(i);
        }
        System.out.println("No of distinct elements are : " + numSet.size());
    }
}
