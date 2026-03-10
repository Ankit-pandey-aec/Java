public class Factorial {
    public static void main(String[] args) {
        Table.greet("Factorial Calculator....\n");
        System.out.println("The factorial is : " + factorialCalculator(Table.inputNumber()));
    }
    public static long factorialCalculator(int number){
        long factorial = 1;
        while (number > 1){
            factorial *= number;
            number--;
        }
        return factorial;
    }
}
