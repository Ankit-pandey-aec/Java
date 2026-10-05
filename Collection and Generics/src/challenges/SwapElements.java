package challenges;

import java.util.Arrays;
import java.util.List;

public class SwapElements {
    public static void main(String[] args) {
        List<String> stringList = Arrays.asList("Ankit","Aman","Ayush","Aniket");
        swap(stringList,1,3);
        System.out.println(stringList);
        List<Integer> numList = Arrays.asList(1,2,5,8,7);
        swap(numList,2,4);
        System.out.println(numList);
    }
    public static <E> void swap(List<E> list , int firstInd , int secInd){
        E temp = list.get(firstInd);
        list.set(firstInd,list.get(secInd));
        list.set(secInd,temp);
    }
}
