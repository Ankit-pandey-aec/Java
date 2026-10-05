import java.util.Scanner;

public class NumberGuessing {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the number guessing game...\n");
        int random = (int) (Math.random() * 100);
        int num;
        do {
            System.out.print("Please Enter a number to guess : ");
            num = scanner.nextInt();
            if (num > random){
                System.out.println("You have entered a larger number.");
            } else if (num < random){
                System.out.println("You have entered a smaller number.");
            }
        }while (num != random);
        System.out.println("Hurrey! you have guessed it right...." + random);
    }
}
