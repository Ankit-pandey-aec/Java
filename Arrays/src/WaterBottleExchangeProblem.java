public class WaterBottleExchangeProblem {
    public static void main(String[] args) {
        System.out.println(noOfBottles(20,2,3));
    }
    public  static int noOfBottles(int money, int price, int exchange){
        return (money / price) + ((money / price) - 1)/(exchange - 1);
    }
}
