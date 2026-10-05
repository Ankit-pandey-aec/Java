import java.util.Scanner;

public class IsPalindromeUsingRecursion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to palindrome checker...\n");
        System.out.print("Enter a word to check : ");
        String word = scanner.next();
        System.out.println("The given word is a : " + (isPalindrome(word) ? "Palindrome" : "Not a Palindrome"));
    }
    public static boolean isPalindrome(String str){
        if (str.length() <= 1){
            return true;
        }
        if (str.charAt(0) != str.charAt(str.length() - 1)){
            return false;
        }
        String subStr = str.substring(1 , str.length() - 1);
        return isPalindrome(subStr);
    }
}
