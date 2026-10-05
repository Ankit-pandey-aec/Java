import java.util.Scanner;

public class AbsoluteValue {
    public static void main(String[] args) {
        System.out.println("welcome to absolute value giver..\n");
        Scanner scan = new Scanner(System.in);
        System.out.print("Please enter a number : ");
        int num = scan.nextInt();
        int absVal = num >= 0 ? num : -num ;
        System.out.println("the absolute value of given number is : " + absVal);
    }
}
