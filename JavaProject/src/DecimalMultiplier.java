import java.util.Scanner;

public class DecimalMultiplier {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Welcome to Multiplication calculator ");
        System.out.print("Enter First Number : ");
        float num1 = scan.nextFloat();
        System.out.print("Enter the second number : ");
        float num2 = scan.nextFloat();
        System.out.println("the multiplication is : " + (num1*num2));
    }
}
