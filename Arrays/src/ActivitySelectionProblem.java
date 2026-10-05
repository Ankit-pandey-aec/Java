/* Activity Selection Problem
Problem Statement

You are given n activities with their start and finish times.

Select the maximum number of activities that can be performed by a single person, assuming a person can only work on one activity at a time.

Example
Activity	Start	Finish
A1		1	2
A2		3	4
A3		0	6
A4		5	7
A5		8	9
A6		5	9

Output
Maximum activities = 4*/

import java.util.*;

public class ActivitySelectionProblem {
    public static void main(String[] args) {

        int[] start = {5,8,5,0,3,1};
        int[] finish = {9,9,7,6,4,2};

        List<Activity> activities = new ArrayList<>();

        for (int i = 0; i < start.length; i++) {
            activities.add(new Activity(start[i], finish[i]));
        }

        activities.sort(Comparator.comparingInt(a -> a.finish));

        int count = 0;
        int lastFinish = 0;

        for (Activity a : activities) {
            if (a.start >= lastFinish) {
                count++;
                lastFinish = a.finish;
            }
        }

        System.out.println(count);
    }
}

class Activity {
    int start;
    int finish;

    Activity(int start, int finish) {
        this.start = start;
        this.finish = finish;
    }
}
