/*

1. Find the Largest Element in an Array
🔸 Problem:
Given an array of integers, find and print the largest element.

🔸 Approach:
Initialize a variable max with the first element.

Traverse the array and compare each element with max.

Update max if a larger element is found.

output : Largest element is: 89



*/
public class LEA {
    public static void main(String args[]) {
        int[] arr = { 14, 5, 2, 10, 2, 01, 12, 41, 66, 07, 17 };
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("The Maximum Element is :" + max);
    }
}
