package advance.coding.fsp.recursion;

public class BinarySearch {
    public static void main(String[] args) {
        int[] numArr = {1, 2, 3, 7 ,9,11,17};
        System.out.println(binarySearch(numArr, 0, numArr.length - 1, 18));
    }
    public static boolean binarySearch(int[] arr, int low, int high, int target){
        if (low > high) return false;
        int middle = (low + high) / 2;
        if (target == arr[middle]) return true;
        if (target > arr[middle]){
          return   binarySearch(arr, middle + 1,high,target);
        }
        else {
            return binarySearch(arr , low, middle - 1 , target);
        }
    }
}
