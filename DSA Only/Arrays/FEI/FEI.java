/*
18. Find Equilibrium Index
🔸 Problem:
Find an index where sum of elements on left = sum on right.

🔸 Approach:
Calculate total sum of array.

Iterate and subtract elements to get right sum, compare with left.

*/

package FEI;

public class FEI {
    public static void main(String[] args) {
        int arr[] = { 2, 1, 3, 5, 2, 2, 2 };
        int totalSum = 0;

        for (int num : arr) {
            totalSum = totalSum + num;

        }
        int leftSum = 0;
        for (int i = 0; i < arr.length; i++) {
            totalSum = totalSum - arr[i];

            if (leftSum == totalSum) {
                System.out.println("Equilibrium index :" + i);
                return;
            }
            leftSum += arr[i];
        }
        System.out.println("No Equilibrium index Founded.");
    }
}
