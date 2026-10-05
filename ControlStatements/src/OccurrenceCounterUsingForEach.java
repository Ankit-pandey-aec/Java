import utilities.JavaUtility;

import java.util.Scanner;

public class OccurrenceCounterUsingForEach {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to smart searcher...\n");
        int[] numArr = JavaUtility.inputArray();
        System.out.print("Enter the number you want to know how many times it occurred : ");
        int num  = scanner.nextInt();
        int noOfOccurrence = occurrenceCounter(numArr , num);
        System.out.println("The number " + num + " has occurred " + noOfOccurrence + " times in the array.");
    }
    public static int occurrenceCounter(int[] numArr, int search){
        int occur = 0;
        for (int num : numArr){
            if (num == search){
                occur++;
            }
        }
        return occur;
    }
}
