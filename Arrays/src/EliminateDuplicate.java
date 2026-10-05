import java.util.Arrays;

public class EliminateDuplicate {
    public static void main(String[] args) {
        int[] arr = {8,9,60,8,1,2,2,3,4};
        Arrays.sort(arr);
        int[] newArr = new int[arr.length];
        int j = 1;
        newArr[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i-1] != arr[i]) {
                newArr[j] = arr[i];
                j++;
            }

        }
        for (int i : newArr) {
            System.out.printf("%d ", i);
        }
    }
}
