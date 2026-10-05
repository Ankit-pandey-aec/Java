package challenges;

import java.util.PriorityQueue;
import java.util.Queue;

public class StudentPriorityQueue {
    public static void main(String[] args) {
        Queue<Student> queue = new PriorityQueue<>((o1, o2) -> o1.grade() - o2.grade());
        queue.offer(new Student("Ankit",'B'));
        queue.offer(new Student("Aniket",'A'));
        queue.offer(new Student("Aman" , 'C'));
        queue.offer(new Student("Chaman" , 'D'));
        queue.offer(new Student("Amar" , 'C'));
        while (!queue.isEmpty()){
            System.out.println(queue.poll());
        }
    }


    private record Student(String name, char grade) {

        @Override
            public String toString() {

                return name + " : " + grade;
            }
        }

}
