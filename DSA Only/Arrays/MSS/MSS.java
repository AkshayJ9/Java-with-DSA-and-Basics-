/*
11. Kadane’s Algorithm (Maximum Subarray Sum)
🔸 Problem:
Find the contiguous subarray with the maximum sum.

🔸 Approach:
Use maxEndingHere and maxSoFar.

At each step, choose max between current element and sum so far.

    // in kadans rule first value of number is not -ve that will always in +ve number only
        // 9 - 5 + 9 + 7 - 3 + 8 + 10 = 35
        // so we will take first value of array as maxEndingHere and maxSoFar




🔸 Time Complexity : O(n)
🔸 Space Complexity : O(1)

*/

public class MSS {
    public static void main(String args[]) {
        int[] arr = { -5, 9, -5, 9, 7, -3, 8, 10 };

        int maxSoFar = arr[0];
        int maxEndingHere = arr[0];

        for (int i = 1; i < arr.length; i++) {
            maxEndingHere = Math.max(arr[i], maxEndingHere + arr[i]);
            maxSoFar = Math.max(maxSoFar, maxEndingHere);

        }
        System.out.println("The Maximum subarray sum :" + maxSoFar);
    }
}