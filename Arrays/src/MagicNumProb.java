public class MagicNumProb {
    public static void main(String[] args) {
        int num = 12313;
        int digitSum = 0;
        do {
            digitSum = digitalSum(num);
            num = digitSum;
        } while (digitSum >= 10);
        if (digitSum == 1) {
            System.out.println("The given number is a magic number " + digitSum);
        } else {
            System.out.println("The given number is not a magic number " + digitSum);
        }
    }


    public static int digitalSum(int num) {
        int digitSum = 0;
        while (num != 0) {
            digitSum += num % 10;
            num /= 10;
        }
        return digitSum;
    }
}

