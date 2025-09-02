/*

7. Count Frequency of Each Element
🔸 Problem:
Print frequency of each element in the array.

🔸 Approach:
Use a HashMap to store frequency counts.

*/

package CFRA;

import java.util.HashMap;
import java.util.Map;

public class CFRA {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 10, 30, 40, 20, 20 };

        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
