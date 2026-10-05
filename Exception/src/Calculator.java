import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Calculator");
        System.out.print("Please enter the first number: ");
        int firstNumber = input.nextInt();
        System.out.print("Please enter the second number: ");
        int secondNumber = input.nextInt();
        System.out.println(divide(firstNumber, secondNumber));

    }

    public static int divide(int dividend, int divisor) {
        try {
            return dividend / divisor;
        } catch (ArithmeticException e) {
            if (e.getMessage().equals("/ by zero")) {
                System.out.println("Division by zero , invalid input");
                return -1;
            } else {
                throw e;
            }
        } catch (Exception e) {
            System.out.println("General Exception");
            return -1;
        } finally {
            System.out.println("I am in Finally");
        }
    }
}
