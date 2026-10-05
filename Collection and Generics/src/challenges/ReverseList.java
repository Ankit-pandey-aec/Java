package challenges;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReverseList {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4);
        System.out.println(list);
        System.out.println(list.size());
        int lastIndex = list.size() - 1;
        for (int i = 0; i<(lastIndex -i); i++) {
            Integer temp = list.get(i);
            list.set(i,list.get(lastIndex - i));
            list.set((lastIndex -i),temp);
        }
        System.out.println(list);
    }
}
