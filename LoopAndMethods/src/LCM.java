public class LCM {
    public static void main(String[] args) {
        Table.greet("LCM calculator...\n");
        int lcm =   findLCM(Table.inputNumber() , Table.inputNumber());
        System.out.println("The LCM of the given numbers is : " + lcm);
    }
    public  static  int findLCM (int num1 , int num2) {
        int i = 1;
        while (true) {
            int factor = (num1 * i);
            if (factor % num2 == 0) {
                return factor;
            }
            i++;
        }
    }
}
