package challenges;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class UniqueCharCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please entre a string : ");
        String str = sc.nextLine();

        System.out.printf("The above String contains %d unique characters.",uniqueChar(str.toLowerCase()));
    }
    public static int uniqueChar(String string){
        if (string == null) return 0;
        Set<Character> set = new HashSet<>();
        for (char c : string.toCharArray()) {
            set.add(c);
        }
        return set.size();
    }
}
