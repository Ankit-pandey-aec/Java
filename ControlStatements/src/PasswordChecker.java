import java.util.Objects;
import java.util.Scanner;

public class PasswordChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to create your account...\n");
        System.out.print("Please create a password for your account : ");
        String password = scanner.next();
        System.out.println("Your account is successfully created now.");
        passwordChecker(password);

    }
    public static void passwordChecker (String password) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome back to your account.");
        String repass;
        int noOfAttempts = 0;
        do {
            System.out.print("Please enter your password for authentication : ");
            repass = scanner.next();
            noOfAttempts++;
        } while (!Objects.equals(repass, password) && noOfAttempts < 5);
        if (noOfAttempts == 5){
            System.out.println("You have exceeded your no of attempts.\nYour account has been locked now.");
        } else {
            System.out.println("Enjoy, you have successfully entered your account.");
        }

    }
}
