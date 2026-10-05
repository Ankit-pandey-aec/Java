import java.util.Scanner;
import java.util.regex.Pattern;

public class FloatingPoint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter a number : ");
        String str = sc.next();
        if (!(Pattern.matches("[+-]?((\\d+\\.\\d+)|(\\.\\d+))", str))){
            System.out.println("Invalid");
            return;
        }
        System.out.println("valid");
        float num = Float.parseFloat(str);
        System.out.println(num);
    }
}
