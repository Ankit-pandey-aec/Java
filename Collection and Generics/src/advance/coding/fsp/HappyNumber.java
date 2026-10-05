package advance.coding.fsp;

import java.util.HashSet;
import java.util.Set;

public class HappyNumber {
    public static void main(String[] args) {
        int num = 19  ;
        Set<Integer> numSet = new HashSet<>();
        int sqSum = 0;
        while (!numSet.contains(num)){
            numSet.add(num);
            sqSum = DigitSquareCalc(num);
            if (sqSum == 1){
                System.out.println("Magic number");
                return ;}
            num = sqSum;
        }
        System.out.println("Not a magic number");
    }
    public static int DigitSquareCalc(int num){
        int sum = 0;
        while (num != 0){
            int digit = num % 10;
            sum += digit * digit;
            num /= 10;
        }
        return sum;
    }
}
