package advance.coding.fsp.priorityqueue;

import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;

public class CollectingCandies {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of test cases : ");
        int testCase = scanner.nextInt();
        while (testCase > 0){
            System.out.print("Enter no of boxes : ");
            int n = scanner.nextInt();
            int time = minimumTime(n);
            System.out.println(time);
            testCase--;
        }
    }
    public static int minimumTime(int n){
        Queue<Integer> priorQueue = new PriorityQueue<>();
        for (int i = 1; i <= n; i++) {
            priorQueue.add(i);
        }
        int time = 0;
        while(priorQueue.size() > 1){
            int first = priorQueue.poll();
            int second = priorQueue.poll();
            int newBox = first + second;
            time += newBox;
            priorQueue.add(newBox);
        }
        return time;
    }
}
