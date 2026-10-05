import java.util.Scanner;

public class KthLargestFactorOfN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N-K pair : ");
        int num = sc.nextInt();
        int k = sc.nextInt();
        int count = 0;
        for (int i = 2; i <= num; i++) {
            if (num % i == 0){
                count++;
            }
            if (count == k){
                System.out.println(i);
                return;
            }
        }
        if (count < k){
            System.out.println("1");
        }
    }
}
