package polymorphism;

import java.util.Scanner;

public class testCalci {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
       int intSum = calc.add(3,4);
       int intSum3 = calc.add(5,8,10);
       double doubleSum = calc.add(3.5,8.5);
       String concatenate = calc.add("Ankit"," Pandey");
        System.out.printf("%d\n%d\n%f\n%s\n",intSum,intSum3,doubleSum,concatenate);

    }
}
