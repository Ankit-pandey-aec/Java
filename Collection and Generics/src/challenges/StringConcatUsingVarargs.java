package challenges;

public class StringConcatUsingVarargs {
    public static void main(String[] args) {
        System.out.println("Welcome to String concatenator.\n");
        System.out.println(strConcat("Ankit","Kumar","Pandey"));
        System.out.println(strConcat("I","am"));
    }
    public static String strConcat(String... str){
        StringBuilder sb = new StringBuilder();
        for (String s : str) {
            sb.append(s).append(" ");
        }
        return sb.toString();
    }
}
