package in.kgcoding.LambdaAndStream.Challenge112;

import java.util.Locale;
import java.util.Optional;

public class OptionalString {
    public static void main(String[] args) {
        System.out.println(stringOptional(null));
        System.out.println(stringOptional(""));
        System.out.println(stringOptional("Ankit"));


    }
    public static Optional<String> stringOptional(String str){
        if (str == null || str.isEmpty()){
            return Optional.empty();
        }
        return Optional.of(str.toUpperCase());
    }
}
