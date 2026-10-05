package advance.coding.fsp;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class BinarySearchArrayList {
    public static void main(String[] args) {
        int target = 85;
        List<Integer> numArr = Arrays.asList(1, 2, 3, 4 , 5 ,79 ,1,-5,8);
        System.out.println(BinarySearch(numArr,target));
    }
    public static int BinarySearch(List<Integer> arr, int target){
        Collections.sort(arr);
        int low = 0;
        int high = arr.size() - 1;
        while (low != high) {
            int middle = (low + high) / 2;
            if (target == arr.get(middle)) return middle;
            else if (target > arr.get(middle)) {
                low = middle + 1;

            } else {
                high = middle - 1;
            }
        }
        if (target == arr.get(low)) return low;
        return -1;
    }
}
