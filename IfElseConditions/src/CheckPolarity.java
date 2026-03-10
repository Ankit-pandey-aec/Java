import java.util.Scanner;

public class CheckPolarity {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter a number : ");
        int num = input.nextInt();

        if (num>0) {
            System.out.println("The given number is positive.");
        }
            else if (num<0){
            System.out.println("the given number is negative.");
            }
         else {
            System.out.println("The given number is 0(zero).");
        }
    }
}