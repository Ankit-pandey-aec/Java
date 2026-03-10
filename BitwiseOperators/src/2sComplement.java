import java.util.Scanner;

class Complement {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Complementor...\n");
        System.out.print("Please enter a number : ");
        int num = input.nextInt();
        String bitNum = Integer.toBinaryString(num);

        int not = ~num + 1;
        String bitNot = Integer.toBinaryString(not);

        System.out.println(bitNum + " is the binary  form of the given number and\n" + bitNot +
                "\nis the complemented binary form of the given number and the result is : " + not);
    }
}
