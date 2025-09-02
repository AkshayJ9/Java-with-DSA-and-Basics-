/*

2. Find the Second Largest Element in the Array
🔸 Problem:
Find the second largest unique element in the array.

🔸 Approach:
Use two variables first and second.

Traverse and update both if a larger value is found.

*/

public class SLE {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 80, 60, 70, 90, 90 };
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && num != first) {
                second = num;
            }
        }
        if (second == Integer.MAX_VALUE) {
            System.out.println("There is no any Second Largest Element...");
        } else {
            System.out.println("The Second Largest Largest Element is :" + second);
        }
    }
}
