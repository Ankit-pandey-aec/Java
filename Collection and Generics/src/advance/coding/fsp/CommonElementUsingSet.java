package advance.coding.fsp;

import java.util.HashSet;
import java.util.Set;

public class CommonElementUsingSet {
    public static void main(String[] args) {
        int[] numArr1 = {1,2,3,4,5};
        int[] numArr2 = {3,4,5,6,7};

        Set<Integer> numSet = new HashSet<>();
        for (int i : numArr1) {
            numSet.add(i);
        }
        for (int j : numArr2) {
            if (numSet.contains(j)){
                System.out.printf("%d ", j);
            }
        }

    }
}
