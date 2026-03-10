import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the Simple Interest Calculator \n");
        System.out.print("Enter the Principle Amount : ");
        float principle = sc.nextFloat();
        System.out.print("Enter the time duration (in years) : ");
        float time = sc.nextFloat();
        System.out.print("Enter the rate of interest : ");
        float rate = sc.nextFloat();
        float interest = (principle * time * rate) / 100;
        System.out.println("The interest is : " + interest +" Rs");
    }
}
