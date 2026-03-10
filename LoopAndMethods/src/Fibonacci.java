import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Fibonacci series...\n");
        System.out.print("Please enter a number : ");
        int num = sc.nextInt();
        printFibonacci(num);

    }
    public static void printFibonacci (int num) {
        if (num < 1){
            System.out.println("Invalid input");
            return;
        }

            System.out.print("The Fibonacci series till " + num + " is : ");
            System.out.print("0  1  ");

       int previous2 = 0;
        int previous1 = 1;
        int present;
        while ((previous1 + previous2) <= num){
            present = previous1 + previous2;
            System.out.print(present + "\t");
            previous2 = previous1;
            previous1 = present;
        }
    }

}

