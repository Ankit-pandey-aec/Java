import java.util.Scanner;

public class SkipOddUsingContinue {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.out.println("Even numbers printer...\n");
        System.out.print("Enter the last limit : ");
        int limit = scanner.nextInt();
        for (int i = 0 ; i <= limit ; i++){
            if (i % 2 != 0){
                continue;
            }
            System.out.println(i);
        }
    }
}
