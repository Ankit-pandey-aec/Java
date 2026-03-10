import java.util.Scanner;

public class GreatestOfThree {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.print("Please Enter Three numbers : ");
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();

        if (a>b){
            if (a>c){
                System.out.println("The largest number is : " + a);
            }else {
                System.out.println("The Largest number is : " + c);
            }
        } else if (b>c){
            System.out.println("The largest number is : " + b);
        }else {
            System.out.println("The largest number is : " + c);
        }
    }
}
