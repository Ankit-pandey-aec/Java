import java.util.Scanner;

public class Perimeter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the sides of rectangle in meters  : ");
       float a = sc.nextFloat();
        float b = sc.nextFloat();
        float c = sc.nextFloat();
        float d= sc.nextFloat();
        float perimeter = a+b+c+d;
        System.out.println("The perimeter of the rectangle is : " + perimeter + " meters" );
    }
}
