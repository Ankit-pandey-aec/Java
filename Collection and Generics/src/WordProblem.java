import java.util.LinkedHashMap;
import java.util.Map;

public class WordProblem {
    public static void main(String[] args) {
        int n = 4;
        String[] str = {"bcdef", "abcdefg" , "bcde" , "bcdef"};
        Map<String,Integer> strMap = new LinkedHashMap<>();

        for (String s : str) {
            if(strMap.containsKey(s)){
                strMap.put(s , strMap.get(s) + 1);
            } else {
                strMap.put(s,1);
            }
        }
        System.out.println(strMap.size());
        for (String s : strMap.keySet()) {
            System.out.printf("%s %d \n", s ,strMap.get(s));
        }
    }
}
