import java.util.Scanner;

public class PrimeCheckerUsingFor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to prime checker...\n");
        System.out.print("Please enter a number : ");
        int num = scanner.nextInt();
        boolean isPrime = primeChecker(num);
        if (isPrime){
            System.out.println("Prime number.");
        } else {
            System.out.println("Not a prime number.");
        }
    }
    public static boolean primeChecker(int num){
        if (num < 1){
            System.out.println("invalid input");
            return false;
        } else if (num == 1) {
            return false;
        } else if (num == 2) {
            return  true;
        }else if (num % 2 == 0){
            return false;
        } else {
            for (int i = 3; i < num ; i += 2){
                if (num % i == 0){
                    return false;
                }
            }
        }
        return true;
    }


}
