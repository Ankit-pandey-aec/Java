import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the breath of the triangle (in meters): ");
        int breath = sc.nextInt();
        System.out.print("Enter the height of the triangle (in meters) : ");
        int height = sc.nextInt();
        System.out.println("Area of the triangle is : " + 0.5*breath*height +" meters2");

    }
}
