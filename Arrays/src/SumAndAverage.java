import util.JavaUtility;

public class SumAndAverage {
    public static void main(String[] args) {
        System.out.println("Welcome to sum and average calculator...\n");

        int[] arr = JavaUtility.inputArray();
        long sum = sum(arr);
        double avg = avg(arr);
        System.out.println("The sum of all the numbers is : " + sum);
        System.out.println("The average of all the numbers is : " + avg);
    }


    public static long sum(int[] array){
        int i = 0 ;
        long sum = 0;
        while (i < array.length){
            sum += array[i];
            i++;
        }
        return sum;
    }
    public static double avg (int[] array) {
        double sum = sum(array);
        return sum/ array.length;
    }
}
