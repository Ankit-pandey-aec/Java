import util.JavaUtility;

public class SumAvg2DArr {
    public static void main(String[] args) {
        System.out.println("Welcome to sum and average calculator of 2D Array...\n");
        int[][] numArr = JavaUtility.input2DArray();
        long sum = sum2DArray(numArr);
        double avg = avg2DArray(numArr);
        System.out.println("The sum of all the elements of the given array is : " + sum);
        System.out.println("The avg of all the elements of the given array is : " + avg);
    }
    public static long sum2DArray(int[][] numArr){
        long sum = 0;
        int i = 0;
        while (i < numArr.length){
            int j = 0;
            while (j < numArr[i].length){
                sum += numArr[i][j];
                j++;
            }
            i++;
        }
        return sum;
    }
    public static double avg2DArray(int[][] numArr){
        int i = 0 , count =0;
        while (i < numArr.length){
            int j = 0;
            while (j < numArr[i].length){
                count++;
                j++;
            }
            i++;
        }
        return   (double) sum2DArray(numArr)  / count;
    }
}
