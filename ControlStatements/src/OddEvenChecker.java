import java.util.Scanner;

public class OddEvenChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter a number : ");
        int num = sc.nextInt();
        String statement = num % 2 == 0 ? "The given number is even" : "The given number is odd";
        System.out.println(statement);
    }
}
