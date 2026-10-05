package utilities;

import java.util.Scanner;

public class JavaUtility {
    public static int[] inputArray(){
        Scanner scan = new Scanner(System.in);
        System.out.print("Please enter the no of elements : ");
        int length = scan.nextInt();
        int[] numArr = new int[length];
        int i = 0;
        while (i < length){
            System.out.print("Please enter element number " + (i+1) + " : ");
            numArr[i] = scan.nextInt();
            i++;
        }
        return numArr;
    }
    public static void displayArray (int[] numArr , String message){
        System.out.print(message);
        int i = 0;
        while (i < numArr.length){
            System.out.print(numArr[i] + " ");
            i++;
        }
    }

    public static int[][] input2DArray () {
        Scanner scan = new Scanner(System.in);
        System.out.println("We are going to create a 2D Array.");
        System.out.print("Please enter the no of rows you want : ");
        int rows = scan.nextInt();
        System.out.print("Please Enter the no of columns you want : ");
        int columns = scan.nextInt();
        int[][] numArr = new int[rows][columns];
        int i = 0 ;
        while (i < rows){
            int j = 0;
            while (j < columns){
                System.out.print("Please enter the element of row no " + (i+1) + " and column no " + (j+1) + " : ");
                numArr[i][j] = scan.nextInt();
                j++;
            }
            i++;
        }
        return numArr;
    }
    public static void print2DArray (int[][] numArr){
        System.out.println("Following is your 2D Array : ");
        int i = 0;
        while (i < numArr.length){
            int j = 0;
            while (j < numArr[i].length){
                System.out.print(numArr[i][j] + " ");
                j++;
            }
            System.out.println();
            i++;
        }
    }
}
