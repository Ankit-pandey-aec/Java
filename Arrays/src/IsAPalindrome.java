import util.JavaUtility;

public class IsAPalindrome {
    public static void main(String[] args) {
        System.out.println("Welcome to palindrome checker...\n");
        int [] numArr = JavaUtility.inputArray();
        boolean isPalindrome = isPalindrome(numArr);
        if (isPalindrome){
            System.out.println("Given array is a palindrome.");
        } else {
            System.out.println("Given array is not a palindrome.");
        }

    }
    public static boolean isPalindrome (int[] numArr){
        if (numArr.length == 1){
            return true;
        }
        int i = 0;
        while (i < numArr.length / 2){
           if (numArr[i] != numArr[(numArr.length -1) - i]){
               return false;
           }
            i++;
        }
        return true ;
    }
}
