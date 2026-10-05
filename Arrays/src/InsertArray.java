public class InsertArray {
    public static void main(String[] args) {
        int[] numArr = {10, 20, 30, 40, 50};
        int[] newNumArr = insertElement(numArr,25,2);
        for (int i : newNumArr) {
            System.out.print(i + " ");
        }

    }
    public static  int[] insertElement(int[] arr , int num, int index){
        int[] newArr = new int[arr.length + 1];
        int i = 0;
        int j = 0;
        while (i < newArr.length) {
            if (i == index){
               newArr[i] = num;
               i++;
           }
            newArr[i] = arr[j];
           i++;
           j++;
        }
        return newArr;
    }
}
