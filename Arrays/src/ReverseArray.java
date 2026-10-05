import util.JavaUtility;

public class ReverseArray {
    public static void main(String[] args) {
        System.out.println("Welcome to an array reversal algorithm...\n");
        int[] numArr = JavaUtility.inputArray();
        reverseOfArray(numArr);
        JavaUtility.displayArray(numArr , "Here is your reversed array : ");

    }
    public static void reverseOfArray(int[] numArr){
        if (numArr.length < 2){
            return ;
        }
        int i = 0, revIndex = numArr.length - 1;
        while (true){
            int temp = numArr[i];
            numArr[i] = numArr[revIndex];
            numArr[revIndex] = temp;
            i++;
            revIndex--;
            if (i >= revIndex){
                return ;
            }
        }

    }
}
