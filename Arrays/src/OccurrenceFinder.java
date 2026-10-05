import util.JavaUtility;

import java.util.Scanner;

public class OccurrenceFinder {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Welcome to the occurrence finder");
          int[] myArr = JavaUtility.inputArray();
        System.out.print("Enter the number you want to find : ");
        int num = scan.nextInt();

        int occurrences = occurrenceFinder(myArr , num);
        System.out.println("The given number is occurred " + occurrences + " times in the array.");
    }
    public static int occurrenceFinder(int[] arr , int num){
        int i = 0;
        int count = 0;
        while (i < arr.length){
            if (num == arr[i]) {
                count++ ;
            }
            i++;
        }
            return count;
    }
}
