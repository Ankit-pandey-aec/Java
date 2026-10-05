import java.util.Scanner;

public class SentenceMaking {
    public static void main(String[] args) {
       String[] strArr =  inputStrings();
       StringBuilder sb = new StringBuilder();

       for (String str : strArr){
           sb.append(str);
       }
        System.out.println(sb + "\b.");

    }
    public static String[] inputStrings(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to String input...\n");
        System.out.print("Please tell how many words you want to enter : ");
        int length = scanner.nextInt();
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            System.out.printf("Please enter the %d word : ",(i+1));
            strArr[i] = scanner.next() + " ";
        }
        return strArr;
    }
}
