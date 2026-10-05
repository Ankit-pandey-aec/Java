
public class SecondLargestInArray {
    public  static void main (String... args){
        int[] numArr = {-1,5,-30,85,12};
        int largest = Integer.MIN_VALUE;
        int secondLargest = 0;
        for (int j : numArr) {
            if (j > largest) {
                secondLargest = largest;
                largest = j;
            }
            else if(j > secondLargest && j != largest){
                secondLargest = j;
            }
        }
        System.out.println(secondLargest);
    }

}
