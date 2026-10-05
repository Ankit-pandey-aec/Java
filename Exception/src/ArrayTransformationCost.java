import java.util.Arrays;
import java.util.Scanner;

public class ArrayTransformationCost {

    public static long minOperations(int[] A, int n, int k) {

        // Step 1: Check feasibility
        // All elements must have the same remainder mod K
        int baseRem = A[0] % k;
        for (int i = 1; i < n; i++) {
            if (A[i] % k != baseRem) {
                return -1;  // Cannot make all equal
            }
        }

        // Step 2: Sort and find median
        Arrays.sort(A);
        int median = A[n / 2];  // Middle element minimizes total absolute deviation

        // Step 3: Calculate total operations
        long totalOps = 0;
        for (int i = 0; i < n; i++) {
            totalOps += Math.abs(A[i] - median) / k;
        }

        return totalOps;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of the array : ");
        int n = sc.nextInt();
        System.out.print("Enter the elements of the array : ");
        int[] A = new int[n];
        for (int i = 0; i < n; i++) {
            A[i] = sc.nextInt();
        }
        System.out.print("Enter the value to be added or subtracted : ");
        int k = sc.nextInt();

        System.out.println("The minimum number of required operations is : " + minOperations(A, n, k));
    }
}

