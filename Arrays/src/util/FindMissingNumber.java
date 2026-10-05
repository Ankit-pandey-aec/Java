package util;

public class FindMissingNumber {
    public static void main(String[] args){
        int[] numArr = {1,2,3,4,6,7,8};
        System.out.println(FindingMissingNumber(numArr));
    }
    public  static int FindingMissingNumber(int[] arr){
        int n = arr[arr.length -1];
        int actualSum = n * (n+1) / 2;
        int arrSum = 0;
        for (int i : arr) {
            arrSum += i;
        }
        return actualSum - arrSum;
    }
}
