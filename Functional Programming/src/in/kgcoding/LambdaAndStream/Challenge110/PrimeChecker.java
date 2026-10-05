package in.kgcoding.LambdaAndStream.Challenge110;

import java.util.Scanner;

public class PrimeChecker {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Please Enter a number : ");
        int inputNum = scanner.nextInt();

        Checker primeCheck = num -> {
            if (num <= 1) return false;
            if (num == 2 || num == 3) return true;
            if (num % 2 == 0) return false;
            for (int i = 3; i <= Math.sqrt(num); i += 2) {
                if (num % i == 0)
                    return false;
            }
            return true;
        };
        if (primeCheck.check(inputNum)) {
            System.out.print("The given number is a prime.");
        } else {
            System.out.print("The given number is a not prime.");
        }
    }
}
