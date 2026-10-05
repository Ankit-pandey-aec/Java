public class Testing {
    final int PI;
    Testing(){
        this.PI = 3;
    }
    public static void main(String[] args) {
        Testing ts = new Testing();
        System.out.println(ts.PI);
        //ts.PI = 2;

       // printPattern(50);
    }
    public static void printPattern(int row){
        for (int i = 1; i <= row; i++) {
            System.out.printf("%100s%n",print(i));
        }
    }
    public static String print (int num){

        if (num == 1){
            return " *";
        }
        return " *" + print(num - 1);
    }
}
