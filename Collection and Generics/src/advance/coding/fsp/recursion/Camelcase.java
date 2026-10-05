package advance.coding.fsp.recursion;

public class Camelcase {
    public static void main(String[] args) {
        System.out.println(camelCase("saveChangesInTheEditor"));
        System.out.println(camelCase("ankitKumarPandey kumar"));
    }
    static int camelCase(String str){
        if (str.isEmpty() || !(str.charAt(0) >= 'a' && str.charAt(0) <= 'z')) return -1;
        int count = 1;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= 'A' && str.charAt(i) <= 'Z'){
                count++;
            }
            if (str.charAt(i) == ' ') break;
        }
        return  count;
    }
}
