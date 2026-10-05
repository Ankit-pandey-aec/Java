import java.util.Scanner;

public class IceCreamParlour {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int amount = sc.nextInt();
        int samples = sc.nextInt();
        int[] iceArr = new int[samples];

        for (int i = 0; i < samples; i++) {
            iceArr[i] = sc.nextInt();
        }
        int[] index = icecreamParlour(amount,iceArr);
        for (int i : index) {
            System.out.print(i + " ");
        }
    }
    public static int[] icecreamParlour(int m , int[] cost) {

        for (int i = 0; i < cost.length; i++) {
            for (int j = i + 1; j < cost.length; j++) {
                if (cost[i] + cost[j] == m) {
                    return new int[]{i + 1, j + 1};
                }
            }
        }
        return new int[]{0,0};
    }
}





