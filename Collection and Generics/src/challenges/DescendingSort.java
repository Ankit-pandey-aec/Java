package challenges;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class DescendingSort {
    public static void main(String[] args) {
        List<String> str = Arrays.asList("Ant", "Bear", "Lion", "Elephant", "Zebra");
        System.out.println(str);
   //    Collections.sort(str);
//        System.out.println(str);
        descendingSort(str);
        System.out.println(str);
    }
    public static void descendingSort(List<String> str){
        str.sort((str1 , str2) -> str2.charAt(0) - str1.charAt(0));
    }
}
