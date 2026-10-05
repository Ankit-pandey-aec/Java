import utilities.JavaUtility;

import java.util.Scanner;

public class MaxArrayUsingForEach {
    public static void main(String[] args) {
        System.out.println("Welcome to largest element of an array finder...\n");
        int[] numArr = JavaUtility.inputArray();
        int maxNum = maxElementSearch(numArr);
        System.out.println("The maximum number of the array is : " + maxNum);

    }

     public static int maxElementSearch(int[] numArr){
        int max = Integer.MIN_VALUE;
        for (int num : numArr){
            if (num  > max){
                max = num;
            }
        }
        return max ;
     }
}
