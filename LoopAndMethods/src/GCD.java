import java.util.Scanner;

public class GCD {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Hello and Welcome to gCD Calculator.....\n ");
        System.out.print("Please enter a number : ");
        int first = scanner.nextInt();
        System.out.print("Again please Enter a number : ");
        int second = scanner.nextInt();
        int gcd = gcd(first,second);
        System.out.println("The GCD of two numbers is : " + gcd);

    }
    public static int gcd(int num1 , int num2 ){
        int i = least(num1 , num2) ;
        while (i > 1){
            if (num2 % i == 0 && num1 % i == 0){
                return i;
            }
            i--;
        }
     return  1;
    }
    public static int least (int num1 , int num2){
        if (num1<num2){
            return num1;
        }
        else {
            return num2;
        }
    }
}
