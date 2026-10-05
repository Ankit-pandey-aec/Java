package in.kgcoding.LambdaAndStream.Cahllenege111;

import java.util.Scanner;
import java.util.stream.LongStream;

public class FunctionalFactorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter a positive integer : ");
        long num = sc.nextLong();

        long result = LongStream.rangeClosed(2,num)
                .reduce(1, (a,b) -> a*b);
        System.out.println(result);
    }
}
