import java.util.Scanner;

public class LeftShift {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Left-Shift Operator(multiplied by 2)..\n");
        System.out.print("Please Enter the number which you want to left shift : ");
        int num1 = input.nextInt();
        String bitNum1 = Integer.toBinaryString(num1);
        System.out.print("Please enter how many places do you want to shift : ");
        int num2 = input.nextInt();


       int leftShift = num1 << num2;
        String bitLeftShift = Integer.toBinaryString(leftShift);
        System.out.println(bitNum1);
        System.out.println(bitLeftShift);
        System.out.println("The result is this : " + leftShift);




    }
}
