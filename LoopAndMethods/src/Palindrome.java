import com.sun.source.tree.IfTree;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the Palindrome Checker...\n");
        System.out.print("Please enter a number : ");
        int num = input.nextInt();
        boolean isPalindrome = isPalindrome(num);
        if (isPalindrome){
            System.out.println("The number is a palindrome ");
        } else {
            System.out.println("The number is not a palindrome.");
        }

    }
    public static boolean isPalindrome(int num){

        return num == reverseNumber(num) ;
    }
    public static int reverseNumber (int num) {
        int reverseNum = 0;
        while (num > 0){
            reverseNum = (reverseNum * 10) + (num % 10);
            num /= 10 ;
        }
        return reverseNum ;
    }
}
