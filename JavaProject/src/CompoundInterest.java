import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Welcome to the Compound Interest Calculator \n");

        System.out.print("Enter the Principle Amount : ");
        float principle = scan.nextFloat();

        System.out.print("Enter the time duration (in years) : ");
        float time = scan.nextFloat();

        System.out.print("Enter the rate of interest : ");
        float rate = scan.nextFloat();

        double amount = principle*Math.pow((1+rate/100),time);
        System.out.println("The Amount is : " + amount +" Rs");

        double interest = principle*((Math.pow((1+rate/100),time))-1);
        System.out.println("The interest is : " + interest +" Rs");

    }
}
