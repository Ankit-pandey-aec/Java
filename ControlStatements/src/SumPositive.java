import java.util.Scanner;

public class SumPositive {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to positive summer. Enter 0 to end the sum");
        int num, accumulator = 0;
        do {
            System.out.print("Enter a number : ");
            num = scanner.nextInt();
            if (num <= 0){
                continue;
            }
            accumulator += num;
        }while (num != 0);
        System.out.println("The sum is " + accumulator);
    }
}
