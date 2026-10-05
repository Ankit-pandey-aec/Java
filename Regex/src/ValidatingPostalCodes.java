import java.util.Scanner;
import java.util.regex.Pattern;

public class ValidatingPostalCodes {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter a postal code : ");
        String str = sc.next();
        int count = 0;
        if (!(Pattern.matches("^[1-9][0-9]{5}$", str))){
            System.out.println("Invalid");
            return;
        }
        for (int i = 0; i < str.length() - 2; i++) {
            if (str.charAt(i) == str.charAt(i + 2)){
                count++;
            }
            if (count > 1){
                System.out.println("Invalid");
                return;
            }
        }
        System.out.println("Valid");
    }

}
