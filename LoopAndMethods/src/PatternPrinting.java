import java.util.Scanner;

public class PatternPrinting {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the pattern printing...");
        System.out.print("Enter number of rows : ");
        int rows = input.nextInt();
        printRightHalfPyramid(rows);
        System.out.println("\n");
        printReverseRightHalfPyramid(rows);
        printLeftHalfPyramid(rows);
    }
    public static void printRightHalfPyramid(int rows){
        System.out.println("\nThis is the Right Half pyramid..");
        int i = 0;
        while (i < rows){
            System.out.print("*");
            int j = 0;
            while (j < i){
                System.out.print(" *");
                j++ ;
            }
                System.out.println();
            i++ ;
        }
    }
    public static void printReverseRightHalfPyramid(int rows){
        System.out.println("\nThis is the Reverse Right Half pyramid..");
      while (rows > 0){
         System.out.print("*");
         int j = 1;
         while (j < rows){
             System.out.print(" *");
             j++;
         }
         System.out.println();
         rows --;
      }
    }
    public static void printLeftHalfPyramid (int maxRows) {
        System.out.println("\nThis is the left half pyramid...");
        int rows = maxRows;
        while (rows > 0){
            int j = 0 ;
            while (j < rows - 1){
                System.out.print("  ");
                j++;
            }
            int i = 0;
            while (i <= maxRows - rows){
                System.out.print(" *");
                i++;
            }
            System.out.println();
            rows--;
        }
    }
}

