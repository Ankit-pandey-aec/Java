import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class StringSorting {
    public static void main(String[] args) {
        List<String> strList = Arrays.asList( "Apple" , "Mangoes","cherry","dt" );
        strList.sort((a,b) -> vowelCounter(a) - vowelCounter(b));
        System.out.println(strList);

    }
    static int vowelCounter(String s){
        int count = 0;

        for(char ch : s.toLowerCase().toCharArray()) {
            if("aeiou".indexOf(ch) != -1) {
                count++;
            }
        }

        return count;
    }
}
