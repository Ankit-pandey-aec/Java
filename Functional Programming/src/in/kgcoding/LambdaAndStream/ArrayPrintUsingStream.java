package in.kgcoding.LambdaAndStream;


import java.util.Arrays;

public class ArrayPrintUsingStream {
    public static void main(String[] args) {
        String[] arrStr = {"My","name","is","Ankit","Kumar","Pandey"};
        Arrays.stream(arrStr).forEach(System.out::println);
    }
}
