import java.util.Scanner;

public class MinOf2 {
    public static void main(String[] args) {
        System.out.println("Welcome to minimum finder..\n");
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter two numbers separated by space : ");
        int num1 = scan.nextInt();
        int num2 = scan.nextInt();
        int minNum = num1 < num2 ? num1 : num2;
        System.out.println("The minimum number is " + minNum);

    }
}