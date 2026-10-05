package in.kgcoding.LambdaAndStream;

import java.util.List;

public class Filter {
    public static void main(String[] args) {
        List<String> stringList = List.of("Mango","Banana","PineApples","Cherry","Strawberry","Jackfruit");

       String result =  stringList.stream()
                .filter(str -> str.length() >= 10)
                .reduce("",(str1, str2) -> str1.concat(" ").concat(str2));
        System.out.println(result);
    }
}
