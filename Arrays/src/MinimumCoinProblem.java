import java.util.Arrays;

public class MinimumCoinProblem {
    public static void main(String[] args) {
        int[] coins = {1,2,5,10};
        int target = 23;
        System.out.println(minimumCoinFind(coins, target));
    }
    public static int minimumCoinFind(int[] coins, int target){
       Arrays.sort(coins);
       int noOfCoins = 0;

       for (int i = coins.length - 1; i >= 0 ; i--){
         noOfCoins += target / coins[i];
         target %= coins[i];
       }
       return noOfCoins;
    }

}
