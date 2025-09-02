/*
 8. Find the Missing Number (1 to N)
🔸 Problem:
Given an array of size N-1 with numbers from 1 to N, find the missing number.

🔸 Approach:
Use the formula: sum = n * (n+1) / 2

Subtract sum of array elements from expected sum.


*/

package FMN;

public class FMN {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 6, 7 };
        int n = arr.length + 1;

        int expectedsum = n * (n + 1) / 2;

        int acutualsum = 0;

        for (int num : arr) {
            acutualsum = acutualsum + num;

        }
        int missing = expectedsum - acutualsum;
        System.out.println("The Missing Number is :" + missing);
    }
}
