
// import java.util.Arrays;

// public class ReverseArray {
//     public static void main(String[] args) {
//         int[] a = { 1, 2, 3, 4, 5 };
//         reverse(a);

//     }

//     private static void reverse(int a[]) {

//         int[] reverseArray = new int[a.length];
//         int index = a.length;

//         for (int i = 0; i < a.length; i++) {
//             reverseArray[index - 1] = a[i];
//             index = index - 1;
//         }
//         System.out.println("Original Array = " + Arrays.toString(a));
//         System.out.println("Reverse Array = " + Arrays.toString(reverseArray));
//     }

// }

import java.util.Arrays;

class ReverseArray {
    public static void main(String[] args) {
        int[] a = { 1, 2, 3, 4, 5 };
        reverse(a);
        System.out.println("Recerse array = " + Arrays.toString(a));
    }

    private static void reverse(int a[]) {
        int start = 0;
        int end = a.length - 1;

        while (start < end) {
            a[start] = a[start] + a[end];
            a[end] = a[start] - a[end];
            a[start] = a[start] - a[end];

            start++;
            end--;

        }
    }

}