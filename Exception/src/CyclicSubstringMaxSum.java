import java.util.Scanner;

public class CyclicSubstringMaxSum {

    public static int maxCyclicSum(String s) {
        int n = s.length();

        // Step 1: Double the string to handle cyclic substrings
        String doubled = s + s;
        int totalLen = doubled.length();

        // Sliding window variables
        int[] freq = new int[26];        // frequency of chars in current window
        int windowSum = 0;               // sum of current window
        int maxSum = 0;                  // answer
        int left = 0;                    // left pointer of window

        for (int right = 0; right < totalLen; right++) {
            int ch = doubled.charAt(right) - 'a';

            // Step 2: If duplicate found OR window size exceeds n, shrink from left
            while (freq[ch] > 0 || (right - left + 1) > n) {
                int leftCh = doubled.charAt(left) - 'a';
                freq[leftCh]--;
                windowSum -= (leftCh + 1);  // value = index + 1
                left++;
            }

            // Step 3: Add current character to window
            freq[ch]++;
            windowSum += (ch + 1);

            // Step 4: Update max
            maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter a string : ");
        String s = sc.next();
        System.out.println(maxCyclicSum(s));
    }
}