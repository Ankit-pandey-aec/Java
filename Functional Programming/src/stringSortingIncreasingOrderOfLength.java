import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class stringSortingIncreasingOrderOfLength {
    public static void main(String[] args) {
        List<String> strList = Arrays.asList("Apple", "Ant","Fly" , "Mango","Banana");
        strList.sort((a,b) -> {int n = a.length() - b.length();
        if (n == 0){
         return a.charAt(0) - b.charAt(0);
        }
        return n;});
        System.out.println(strList);
    }
}
