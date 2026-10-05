import java.util.Scanner;

public class Printf {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to concatenate and convert...\n");
        System.out.print("Please enter your first name : ");
        String firstName = scanner.next();
        System.out.print("Please enter your second name : ");
        String secName = scanner.next();
        String fullNameInCap = firstName.concat(" ").concat(secName).toUpperCase();
        System.out.println(fullNameInCap);
    }
}
