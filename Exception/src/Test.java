import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter two numbers : ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        try {
            divideNum(num1,num2);
            System.out.println("ankit");
        } catch (ArithmeticException exception){
            System.out.println(exception.getMessage());
        }
        System.out.println("Program completed");
    }
    public static void divideNum(int a, int b){
        int[] arr = new int[5];
        System.out.println("ankit");
        //System.out.println(arr[5]);
        int result = a/b;
        System.out.printf("The result is %s\n",result);
    }
}
