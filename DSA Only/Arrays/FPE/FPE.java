/*
14. Find Peak Element
🔸 Problem:
Find any element that is greater than its neighbors.

🔸 Approach:
Traverse the array.

If an element is greater than its left and right, it's a peak.

*/

public class FPE {
    public static void main(String args[]) {
        int[] arr = { 10, 1, 2, 0, 3, 10, 80 };
        // int[] arr = { 1, 3, 20, 4, 1, 0 };

        for (int i = 1; i < arr.length - 1; i++) {
            if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) {
                System.out.println("The Peak Element is :" + arr[i]);
                return;
            }
        }
        System.out.println("There is no any peak element preset over here...");

    }
}