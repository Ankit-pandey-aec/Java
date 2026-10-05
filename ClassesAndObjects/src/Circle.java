import java.util.Scanner;

public class Circle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the world of Circles...\n");
        System.out.print("Enter the radius of the circle in cm: ");
        double radius = scanner.nextDouble();
        double circum = 2 * Math.PI * radius;
        double area = Math.PI * radius * radius;
        System.out.println("Circle's circumference is : " + Math.round(circum) + " cm");
        System.out.println("Circle's area is : " + Math.round(area) + " sqcm");
    }
}
