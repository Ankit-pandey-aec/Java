package advance.coding.fsp;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class DistinctElementUsingLinkedHashSet {
    public static void main(String[] args) {
        List<Integer> numList = Arrays.asList(1,2,2,3,4,4,5);
        Set<Integer> numSet = new LinkedHashSet<>(numList);
        System.out.println(numSet);
    }
}
