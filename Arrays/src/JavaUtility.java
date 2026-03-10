import java.util.Scanner;

public class JavaUtility {
    public static int[] inputArray(){
        Scanner scan = new Scanner(System.in);
        System.out.print("Please enter the no of elements : ");
        int length = scan.nextInt();
        int[] numArr = new int[length];
        int i = 0;
        while (i < length){
            System.out.print("Please enter element number " + (i+1) + " : ");
            numArr[i] = scan.nextInt();
            i++;
        }
        return numArr;
    }
}
