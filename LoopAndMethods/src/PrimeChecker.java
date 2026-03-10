public class PrimeChecker {
    public static void main(String[] args) {
        Table.greet("Prime Number Checker...");
       boolean isPrime = primeNumberChecker(Table.inputNumber());
       if (isPrime){
           System.out.println("The given number is a prime.");
       } else {
           System.out.println("The given number is a not a prime.");
       }
    }
    public static boolean primeNumberChecker(int number){
        if (number <= 1){
            return false;
        }
        int i = 2;
        while (i < number){
            if (number % i == 0){
                return false;
            }
            i++;
        }
        return true;
    }
}

