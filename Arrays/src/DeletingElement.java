import util.JavaUtility;

import java.util.Scanner;

public class DeletingElement {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Welcome to Element deleting function...\n");
        int [] arr = JavaUtility.inputArray();
        System.out.print("Which element do you want to delete : ");
        int delete = scan.nextInt();
        int[] newArr = deleteElement(arr , delete);
       JavaUtility.displayArray(newArr , "Here is your new array : ");

    }
    public static int[] deleteElement (int[] arr , int delete){
        int occ = OccurrenceFinder.occurrenceFinder(arr,delete);
        if (occ == 0){
            return arr;
        }
        int [] newArr = new int[arr.length - occ];
        int i = 0 , j = 0 ;
        while (i < arr.length){
            if (arr[i] != delete){
                newArr[j] = arr[i];
                j++;
            }
            i++;
        }
        return newArr;
    }
}
