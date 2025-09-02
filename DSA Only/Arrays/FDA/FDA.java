/*
10. Find Duplicates in Array
🔸 Problem:
Find and print all duplicate elements in the array.

🔸 Approach:
Use HashSet to track unique elements.

Print if an element is already in set.
*/

package FDA;

import java.util.HashSet;
import java.util.Set;

public class FDA {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 6, 6, 4, 5, 2, 1 };
        Set<Integer> seen = new HashSet<>();

        System.out.println("The Duplicate Numbers is :");
        for (int num : arr) {
            if (!seen.add(num)) {
                System.out.println(num);
            }
        }
    }
}
