import java.util.Scanner;

public class And {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);// making input class

        //Taking two numbers input from users and also converting each number into binary form
        System.out.println("Welcome to Bitwise And Calculator...\n");
        System.out.print("Please enter your first number : ");
        int num1 = input.nextInt();
        String bitNum1 = Integer.toBinaryString(num1);
        System.out.print("Again please your second number : ");
        int num2 = input.nextInt();
        String bitNum2 = Integer.toBinaryString(num2);

        //Doing and operation
        int and = num1 & num2 ;
        String bitAnd = Integer.toBinaryString(and) ;

        //Printing the result on console
        System.out.println(bitNum1 + "\n" + bitNum2 + "\n" + bitAnd);
        System.out.println("The result is this : " + and);
        }
    }
