import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        System.out.println("Welcome to Table printer...\n");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter a number to print the table : ");
        int num = scanner.nextInt();
           multiplicationTable(num);

    }
    public static void multiplicationTable(int num){

        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " X " + i + " = " + (num * i));
        }
    }

}
