import util.JavaUtility;

public class MergeArray {
    public static void main(String[] args) {
        System.out.println("Welcome to Array Merging Algorithm...\n");
        System.out.println("Create the first Array.");
        int[] firstArr = JavaUtility.inputArray();//take an array input from user.
        System.out.println("create the second array to be merged.");
        int[] secondArr = JavaUtility.inputArray();//take an array input from user.
        int[] mergedArr = mergeArray(firstArr , secondArr);
        JavaUtility.displayArray(mergedArr, "Here is the merged array : ");//take an array and display the array with message.
    }
    public static int[] mergeArray(int[] firstArr , int[] secondArr){
        boolean isSorted = IsSorted.isSorted(firstArr) && IsSorted.isSorted(secondArr);
        if (!isSorted)  {
            System.out.println("The given Arrays are not sorted.");
            return new int[]{0};
        }

        int[] mrgArr = new int[firstArr.length + secondArr.length];
        int i = 0 , j = 0 , z= 0;
        while (i < firstArr.length && j < secondArr.length ){
            if (firstArr[i]<= secondArr[j] ){
                mrgArr[z++] = firstArr[i++];
            }else {
                mrgArr[z++] = secondArr[j++];
            }
        }
        while (i<firstArr.length){
            mrgArr[z++] = firstArr[i++];
        }
         while (j < secondArr.length){
             mrgArr[z++] = secondArr[j++];
         }
       return mrgArr;
    }
    StringBuilder sb = new StringBuilder();

}
