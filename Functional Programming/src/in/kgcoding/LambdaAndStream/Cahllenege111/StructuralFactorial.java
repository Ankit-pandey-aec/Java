package in.kgcoding.LambdaAndStream.Cahllenege111;

import java.util.Scanner;

public class StructuralFactorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        long result = factorial(num);
        System.out.printf("The factorial is %d",result);
    }
    public  static long factorial (int num){
        if (num == 0) return 1;
        if(num <= 2) return num;
        return num * factorial(num - 1);
    }
}
