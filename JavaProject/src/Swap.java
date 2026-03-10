import java.util.Scanner;

public class Swap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the first number : ");
        int num1 = input.nextInt();
        System.out.print("Enter the first number : ");
        int num2 = input.nextInt();
        int swap = num1;
        num1 = num2;
        num2 = swap;

        System.out.println("Your number is swaped : " + num1 + " " + num2 );


    }
}
