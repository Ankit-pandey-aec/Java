import util.JavaUtility;

public class DiagonalSum2DArray {
    public static void main(String[] args) {
        System.out.println("Welcome to diagonal summer of a 2D Array...\n");
        int[][] numArr = JavaUtility.input2DArray();
        long diaSum = diagonalSum2DAray(numArr);
        System.out.println("the sum of all the diagonal elements is : " + diaSum);
    }
    public static long diagonalSum2DAray(int[][] numArr) {
        long diaSum = 0;
        int i = 0;
        while (i < numArr.length){
            int j = 0;
            while (j < numArr[i].length) {
                if (i==j || j == numArr[i].length - 1 -i){
                    diaSum += numArr[i][j];
                }
                j++;
            }
            i++;
        }
        return diaSum;
    }
}
