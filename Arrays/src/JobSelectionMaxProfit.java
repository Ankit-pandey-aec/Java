import java.util.ArrayList;
import java.util.List;

public class JobSelectionMaxProfit {
    public static void main(String[] args) {
        char[] job = {'A','B','C','D','E'};
        int[] deadline = {};
        int[] profit = {};
        List<Job> jobList = new ArrayList<>();
        for (int i = 0; i < profit.length; i++) {
            jobList.add(new Job(job[i] , deadline[i] , profit[i]));
        }
        int maxProfit = 0;
        jobList.sort((a , b) -> b.deadline - a.deadline);

    }
}
class Job{
    char title;
    int deadline;
    int profit;

    public Job(char title, int deadline, int profit) {
        this.title = title;
        this.deadline = deadline;
        this.profit = profit;
    }}

