import java.util.Scanner;

public class ExclusiveOr {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to EXOR Calculator..\n");
        System.out.print("Please enter a number if you want to see magic : ");
        int numOne = input.nextInt();
        String bitNumOne = Integer.toBinaryString(numOne);
        System.out.print("Sorry to waiting you we also want a another number from you..\n" +
                " please enter a number again : ");
        int numTwo = input.nextInt();
        String bitNumTwo = Integer.toBinaryString(numTwo);

        int exOr = numOne^numTwo;
        String bitExOr = Integer.toBinaryString(exOr);

        System.out.println(bitNumOne + "\n" + bitNumTwo + "\n" + bitExOr);
        System.out.println("The result is this : " + exOr);



    }
}
