package Inheritance;

public class ArrayOperations {
     static class Statistics {
        void mean(){
            System.out.println("Mean of the array");
        }
        void median(){
            System.out.println("Meadian of the array");
        }
    }

    public static void main(String[] args) {
        Statistics oper = new Statistics();
        oper.mean();
        oper.median();
    }
}
