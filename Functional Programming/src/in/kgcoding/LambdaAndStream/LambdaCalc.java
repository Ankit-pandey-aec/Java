package in.kgcoding.LambdaAndStream;

import java.util.function.BinaryOperator;

public class LambdaCalc {
    public static void main(String[] args) {
       BinaryOperator<Integer> multi = (a,b) -> a * b;

        System.out.println(multi.apply(10,20));
    }
}
