import java.util.Scanner;

public class FibonacciUsingRecursion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Fibonacci series printer....\n");
        System.out.print("Enter the no of elements : ");
        int count = scanner.nextInt();
        for (int i = 1; i <= count ; i++){
            System.out.print(fibonacci(i) + " ");
        }
    }
    public static int fibonacci(int n){
        if (n == 1){
            return 0;
        } else if (n == 2){
            return 1;
        }
        return fibonacci(n-1) + fibonacci(n-2);
    }
}
