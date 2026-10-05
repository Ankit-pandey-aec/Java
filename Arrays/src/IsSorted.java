import util.JavaUtility;

public class IsSorted {
    public static void main(String[] args) {
        int[] myArr = JavaUtility.inputArray();
        boolean isSorted = isSorted(myArr);
        if (isSorted){
            System.out.println("The Array is sorted");
        } else {
            System.out.println("The Array is not sorted");
        }
    }
    public static boolean isSorted (int[] arr) {
        return isAscending(arr) || isDescending(arr);

    }
    public static boolean isAscending (int[] arr){
        int i = 1;
        while (i < arr.length){
            if (arr[i] < arr[i-1]){
                return false;
            }
            i++;
        }
        return true;
    }
    public static boolean isDescending (int[] arr){
        int i = 1;
        while (i < arr.length){
            if (arr[i] > arr[i-1]){
                return false;
            }
            i++;
        }
        return true;
    }
}
