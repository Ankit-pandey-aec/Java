import java.util.Scanner;

public class GradeCard {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("welcome to the Grade calculator..\n");
        System.out.print("Please Enter your marks without giving percentage sign : ");
        float marks = scan.nextFloat();
        String grade = marks > 80 ? "High" : (marks >= 50 ? "Moderate" : "Low");
        System.out.println("Your grade is " + grade);
    }
}
