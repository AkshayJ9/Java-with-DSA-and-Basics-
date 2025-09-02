/*
13. Leaders in an Array
🔸 Problem:
Print elements which are greater than all elements to their right.

🔸 Approach:
Traverse from right to left.

Track the maximum so far and print if current is greater.

*/

public interface LA {
    public static void main(String args[]) {
        int[] arr = { 16, 17, 4, 3, 5, 2 };

        int maxFromRight = arr[arr.length - 1];
        System.out.print("Leader :" + maxFromRight + " ");

        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] > maxFromRight) {
                maxFromRight = arr[i];
                System.out.print(maxFromRight + " ");
            }
        }
    }
}
