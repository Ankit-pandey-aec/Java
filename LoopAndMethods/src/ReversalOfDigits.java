public class ReversalOfDigits {
    public static void main(String[] args) {
        Table.greet("Digit Reversal Algorithm...\n");
        System.out.println("The Reversed number is : " + digitReversal(Table.inputNumber()));
    }
    public static int digitReversal(int number) {
        int digit;
        int reverse = 0;
        while (number > 0){
            digit = number % 10;
            reverse =  reverse * 10 + digit;
            number /= 10;
        }
        return reverse;
    }
}
