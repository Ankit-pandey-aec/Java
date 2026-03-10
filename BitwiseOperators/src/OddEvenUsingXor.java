import java.util.Scanner;

public class OddEvenUsingXor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Ood Even Checker ....\n");

        System.out.print("Please enter a number : ");
        int num = input.nextInt();

        if ((num ^ 1) == (num + 1)) {
            System.out.println("This is a Even number");
        } else {
            System.out.println("This is a Odd Number");
        }
    }
}
