import java.util.Scanner;

public class Table {
    public static void main(String[] args) {
        greet("\"Table Printer\"...\n");
        printTable(inputNumber());

    }

    public static void greet(String message){
        System.out.println("Good morning and Welcome to the " + message);
    }

    public static int inputNumber () {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter a number : ");
        return scanner.nextInt();
    }

    public static void printTable (int num){
        System.out.println("Following is the table of " + num + " from 1 to 10.");
        int i =1;
        while (i<=10){
            System.out.println(num + " X " + i + " = " + (num * i));
            i++;
        }
    }
}
