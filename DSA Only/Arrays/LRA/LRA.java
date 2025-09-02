
import java.util.Arrays;

/*
 6. Left Rotate Array by One Position
🔸 Problem:
Rotate the elements of the array to the left by one position.

🔸 Approach:
Store the first element.

Shift all elements to the left.

Place the first element at the end.

*/

public class LRA {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        int temp = arr[0];

        for (int i = 1; i < arr.length; i++) {
            arr[i - 1] = arr[i];
        }
        arr[arr.length - 1] = temp;

        System.out.println("Rotated Array :" + Arrays.toString(arr));
    }
}
