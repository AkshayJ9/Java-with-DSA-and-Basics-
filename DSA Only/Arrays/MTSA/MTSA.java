/*
 15. Merge Two Sorted Arrays
🔸 Problem:
Merge two sorted arrays into one sorted array.

🔸 Approach:
Use two pointers and compare elements from both arrays.

Add smaller to result.

*/

package MTSA;

import java.util.Arrays;

public class MTSA {
    public static void main(String args[]) {
        int[] arr1 = { 1, 2, 3, 4 };
        int[] arr2 = { 5, 6, 7, 8 };
        int[] result = new int[arr1.length + arr2.length];

        int i = 0, j = 0, k = 0;

        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]) {

                result[k++] = arr1[i++];
            } else
                result[k++] = arr2[j++];

        }
        while (i < arr1.length)
            result[k++] = arr1[i++];
        while (j < arr2.length)
            result[k++] = arr2[j++];

        System.out.println("Resultant Merged Array: " + Arrays.toString(result));
    }
}
