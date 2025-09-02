/*
 17. First Non-Repeating Element
🔸 Problem:
Find the first element that appears only once.

🔸 Approach:
Use LinkedHashMap to maintain insertion order.

Store frequency and check which has value 1.

*/

package FNRE;

import java.util.LinkedHashMap;
import java.util.Map;

public class FNRE {
    public static void main(String[] args) {
        int[] arr = { 9, 4, 9, 6, 7, 4, 4, 9, 10, 1, 6 };

        Map<Integer, Integer> Map = new LinkedHashMap<>();

        for (int num : arr) {
            Map.put(num, Map.getOrDefault(num, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : Map.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println("First Non-Repeating Element :" + entry.getKey());
                return;
            }
        }
        System.out.println("There is no ant First Non-Repeating Element.");
    }
}
