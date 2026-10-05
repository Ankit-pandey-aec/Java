package advance.coding.fsp.recursion;

import java.util.HashMap;
import java.util.HashSet;

public class PrintSubset {
    public static void main(String[] args) {
        printSubset("ABC");
    }
    public static void printSubset(String str){
        if (str.isEmpty()) return;
        HashSet<String> strHashSet = new HashSet<>();
        if (!strHashSet.contains(str)){
            System.out.println(str);
        }
        strHashSet.add(str);

        System.out.println(str);
        printSubset(str.substring(1));
        printSubset(str.substring(0,str.length() - 1));

        printSubset(String.valueOf(str.charAt(0) + str.charAt(str.length() - 1)));
        String concatStr = str.substring(1,str.length() - 1);
        printSubset(concatStr);
    }
}
