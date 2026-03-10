public class SumOddNumbers {
    public static void main(String[] args) {
        Table.greet("\"Odd Number Summer\"....\n");
        System.out.println("The sum of all odd number is : " + oddNumberSummer(Table.inputNumber()));

    }
    public static int oddNumberSummer (int limit){
       int sumOddNumber = 0;
        int oddNumber = 1;
        while (oddNumber <= limit){
           sumOddNumber += oddNumber;
            oddNumber += 2;
        }
        return sumOddNumber;
    }
}