import java.util.Scanner;

public class TempConvertor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to temperature convertor : \n");

        System.out.print("Enter temp in Fahrenheit : ");
        float fahren = sc.nextFloat();
        float celsius = (fahren -32)*5/9;
        System.out.println("Temperature in Celsius : " + celsius);


    }
}
