public class StairClimbingProblem {
    public static void main(String[] args) {
        System.out.println(count(8));
    }
    public static  int count(int n){
        if(n <= 1) return 1;
        return count(n - 1) + count(n - 2);
    }
}
