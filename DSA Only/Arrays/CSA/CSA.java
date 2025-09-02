/*
3. Check if the Array is Sorted
🔸 Problem:
Check whether the given array is sorted in ascending order.

🔸 Approach:
Compare each element with its previous one.

If any element is smaller than the previous one, array is not sorted.


*/

public class CSA {

    public static void main(String args[]) {

        int[] arr = { 1, 2, 3, 4, 8, 5, 6, 7, 9 };
        boolean isSorted = true;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                isSorted = false;
                break;
            }
        }
        if (isSorted) {
            System.out.println("The Array List is Sorted...");
        } else {
            System.out.println("The Array List is not Sorted...");
        }

    }
}
