import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        numberGuessingGame((int)(Math.random()*100));
    }
    public static void numberGuessingGame(int unknown){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the number guessing game...\n");
        int num;
        do {
            System.out.print("Please enter a number to guess : ");
            num = scanner.nextInt();
            if (num > unknown){
                System.out.println("You have entered a larger number.");
            } else if (num < unknown){
                System.out.println("You have entered a smaller number.");
            }
        }while (num != unknown);
        System.out.println("You have guessed the number right.\nThe unknown number is : " + unknown);
    }
}
