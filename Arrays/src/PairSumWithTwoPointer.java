import java.util.Arrays;

public class PairSumWithTwoPointer {
    public static void main(String[] args) {
        int[] arr = {5, 7, 3, 2, 8};
        int target = 12;
        System.out.println(twoSum(arr,target));
    }
    public static boolean twoSum ( int[] arr, int target){
        Arrays.sort(arr);
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int sum=arr[start] + arr[end];
            if (sum == target) {
                return true;
            }
            else if(sum<target){
                start++;
            }
            else{
                end--;
            }
        }
        return false;
    }
}