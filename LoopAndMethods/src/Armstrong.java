import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to our Armstrong number checker...");
        System.out.print("Please enter a number to find out it is a Armstrong number or not : ");
        int num = input.nextInt();
        if (isArmstrong(num)){
            System.out.println("Given number is a Armstrong number.");
        } else {
            System.out.println("Given number is not a Armstrong number.");
        }
//        System.out.println(noOfDigits(num));
    }
    public static boolean isArmstrong (int num){
        int originalNum = num;
        int noOfDigits = noOfDigits(num) , finalNumber = 0 ;
        while (num > 0){
            int lastDigit = num % 10;

            finalNumber += pow(lastDigit , noOfDigits);
            num /= 10;
        }
        return finalNumber == originalNum;
    }
    public static int pow(int base , int index){
        int result = 1 ;
        int i = 0 ;
        while (i < index){
            result *= base;
            i++;
        }
        return result;
    }

    public static int noOfDigits(int num){
        int count = 0;
        while (num > 0){
            num /= 10;
            count++ ;
        }
        return count;
    }
}
