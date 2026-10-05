package advance.coding.fsp;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class LargestSequence {
    public static void main(String[] args) {
        List<Integer> numList = Arrays.asList(-5, 1, 2, 5, 4, 3);
        System.out.println(findLargestSequence(numList)); // Outputs: 5
    }

    public static int findLargestSequence(List<Integer> numList) {
        if (numList == null || numList.isEmpty()) {
            return 0;
        }

        Collections.sort(numList); // List becomes: [-5, 1, 2, 3, 4, 5]

        int maxCount = 1; // A single number is a sequence of length 1
        int currentCount = 1;

        for (int i = 0; i < numList.size() - 1; i++) {
            int current = numList.get(i);
            int next = numList.get(i + 1);

            if (current + 1 == next) {
                currentCount++;
            } else if (current != next) {
                // Sequence is broken (ignoring duplicates)
                maxCount = Math.max(maxCount, currentCount);
                currentCount = 1; // Reset for the next sequence
            }
        }

        // Final check to catch a sequence that goes until the end of the list
        return Math.max(maxCount, currentCount);
    }
}
