/*
9. Move All Zeros to End
🔸 Problem:
Move all 0s to the end without changing the order of other elements.

🔸 Approach:
Use a pointer to place non-zero elements, then fill remaining with 0.

*/

package MAZE;

import java.util.Arrays;

public class MAZE {

    public static void main(String[] args) {
        int[] arr = { 1, 0, 3, 8, 0, 652, 0, 6, 5, 0, };
        int index = 0;

        for (int num : arr) {
            if (num != 0) {
                arr[index++] = num;
            }
        }
        while (index < arr.length) {
            arr[index++] = 0;
        }
        System.out.println("The Zeros Moves at end " + Arrays.toString(arr));
    }
}
