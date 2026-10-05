import util.JavaUtility;

public class MaxMinArray {
    public static void main(String[] args) {
        System.out.println("Welcome to the minimum maximum finder.");
        int[] arr = JavaUtility.inputArray();
        int[] minMax = minMax(arr);
        System.out.println("The Minimum number is " + minMax[0] + " and the maximum number is " + minMax[1]);
    }
     public static int[] minMax (int[] arr){
        if (arr.length == 0){
            return new int[]{0,0};
        }
        int min = arr[0];
        int max = arr[0];
        int i = 1;
        while (i < arr.length){
            if (arr[i] < min){
                min = arr[i];
            }
            if (arr[i] > max){
                max = arr[i];
            }
            i++;
        }
        return new int[]{min,max};
     }
}
