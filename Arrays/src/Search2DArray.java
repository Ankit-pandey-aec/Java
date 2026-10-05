import util.JavaUtility;

import java.util.Scanner;

public class Search2DArray {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Welcome to the 2D Array searching programme...\n");
        int[][] numArr = JavaUtility.input2DArray();
        System.out.print("Please enter the element to be searched : ");
        int eleSrh = scan.nextInt();
        boolean isFound = isFound(numArr , eleSrh);
        if (isFound){
            System.out.println("The given element was found in the array.");
        } else {
            System.out.println("The given element was not found in the array.");
        }
    }
    public static boolean isFound(int[][] numArr , int search) {
        int i = 0;
        while (i < numArr.length){
            int j = 0;
            while (j < numArr[i].length){
                if (numArr[i][j] == search){
                    return true;
                }
                j++;
            }
            i++;
        }
        return false;
    }
}
