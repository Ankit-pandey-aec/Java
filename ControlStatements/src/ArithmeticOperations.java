import java.util.Scanner;

public class ArithmeticOperations {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Welcome to the basic arithmetic calculator...\n");
        System.out.print("Please enter a number : ");
        float num1 = scan.nextFloat();
        System.out.print("Please enter a number again : ");
        float num2 = scan.nextFloat();
        System.out.print("Please enter which arithmetic operation do you want to perform (+,-,*,/) : ");
        char operator = scan.next().charAt(0);
        float result = switch (operator){
                                        case '+' -> num1 + num2;
                                        case '-' -> num1 - num2;
                                        case '*' -> num1 * num2;
                                        case '/' -> num1 / num2;
                                        default -> -1;
        };
        System.out.println("The result is : " + result);
    }
}
