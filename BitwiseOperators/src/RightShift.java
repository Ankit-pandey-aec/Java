import java.util.Scanner;

public class RightShift {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the Right Shift Operator(Divided by 2)..\n");
        System.out.print("Enter your number to be right shifted : ");
        int num1 = input.nextInt();
        String bitNum1 = Integer.toBinaryString(num1);

        System.out.print("For how many places ? : ");
        int num2 = input.nextInt();

        int rightShift = num1 >> num2;
        String bitRightShift = Integer.toBinaryString(rightShift);

        System.out.println(bitNum1 + "\n" + bitRightShift);
        System.out.println("The result is this : " + rightShift);

    }

}
