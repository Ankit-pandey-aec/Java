public class DigitSum {
    public static void main(String[] args) {
        Table.greet("Digit Adder...");
        System.out.println("The sum of Digit is : " + digitAdder(Table.inputNumber()));
    }
    public static int digitAdder(int integer){
        int digit ;
        int sumDigit = 0 ;
        while (integer >  0){
            digit = integer % 10;
            sumDigit += digit ;
            integer /= 10;
        }
        return  sumDigit;
    }
}
