import java.util.Scanner;

public class Or {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Bitwise Or Calculator...\n");

        System.out.print("Please enter a number : ");
        int firstNum = input.nextInt();
        String bitFirstNum = Integer.toBinaryString(firstNum);
        System.out.print("sir please enter a number again : ");
        int secondNum = input.nextInt();
        String bitSecondNum = Integer.toBinaryString(secondNum);

        int or = firstNum | secondNum ;
        String  bitOr = Integer.toBinaryString(or);

        System.out.println(bitFirstNum + "\n" + bitSecondNum + "\n" + bitOr);
        System.out.println("The result of Or operation is this : " + or);


    }
}
