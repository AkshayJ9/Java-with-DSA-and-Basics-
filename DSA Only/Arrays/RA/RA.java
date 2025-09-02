
/*
4. Reverse an Array
🔸 Problem:
Reverse the given array in-place.

🔸 Approach:
Use two-pointer approach: one at start, one at end.

Swap the elements and move the pointers.
*/

import java.util.Arrays;

public class RA {
    public static void main(String args[]) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7 };
        int start = 0, end = arr.length - 1;

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = arr[temp];
            start++;
            end--;

        }
        System.out.println("The Reverse Sorted Arrays is :" + Arrays.toString(arr));

    }
}