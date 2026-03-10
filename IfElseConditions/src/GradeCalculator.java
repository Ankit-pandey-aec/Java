import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Your Grade Calculator....\n");
        System.out.print("Enter your marks in percentage : ");
        double marks = input.nextDouble();

        if (marks>=90) {
            System.out.println("You have got A grade");
        } else if (marks>=75) {
            System.out.println("You have got B grade");
        } else if (marks>=60) {
            System.out.println("You have got C grade");
        } else if (marks>=30) {
            System.out.println("You have got D grade");
        } else {
            System.out.println("You have got F grade means you are fail");

        }
    }
}
