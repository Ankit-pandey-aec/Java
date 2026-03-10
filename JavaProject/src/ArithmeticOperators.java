import java.util.Scanner;

public class ArithmeticOperators {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Welcome to my digital calculator \n\n");
        System.out.print("Enter the first number : ");
        int a = (int) scan.nextFloat();
        System.out.print("Enter the first number : ");
        int b= (int) scan.nextFloat();
        System.out.println("The addition of two numbers is : " + (a+b));
        System.out.println("The difference of two numbers is : " + (a-b));
        System.out.println("The multiplication of two numbers is : " + (a*b));
        System.out.println("The division of two numbers is : " + (a/b));
        System.out.println("The remainder of two numbers is : " + (a%b));

    }
}
