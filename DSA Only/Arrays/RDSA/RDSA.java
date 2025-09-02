
import java.util.Arrays;

/*
  5. Remove Duplicates from a Sorted Array
  🔸 Problem:
  Given a sorted array, remove the duplicates in-place and return the new
  length.
  
  🔸 Approach:
  Use a pointer j to track the position of unique elements.
  
  Traverse and compare with the last unique value.
  
  
 */

public class RDSA {
    public static void main(String[] args) {
        int[] arr = { 1, 1, 2, 2, 3, 4, 4, 5 };
        int j = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[j]) {
                j++;
                arr[j] = arr[i];
            }
        }
        int newLengh = j + 1;
        System.out.println("New Length " + newLengh);
        System.out.println("Array after Removing duplicates : " + Arrays.toString(Arrays.copyOf(arr, newLengh)));
    }
}