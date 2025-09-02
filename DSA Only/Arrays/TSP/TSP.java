
import java.util.HashMap;

/*
 ✅ 12. Two Sum Problem
 🔸 Problem:
 Find two indices such that arr[i] + arr[j] = target.
 
 🔸 Approach:
 Use HashMap to store element and its index.
 
 `Check if target - arr[i] exists in map.
 */

// any of two number sum is equal to the target number called two sum problem but the target number is always given 
// and we have to find the two number which sum is equal to the target number
public class TSP {
    public static void main(String args[]) {
        int[] arr = { 2, 7, 11, 15 };
        int target = 18;

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];
            if (map.containsKey(complement)) {

                System.out.println("Indices found:" + map.get(complement) + "," + i);
                System.out.println("Values found: " + complement + ", " + arr[i]);
                System.out.println("Their sum is equal to target: " + target);
                return; // Exit after finding the first pair
            }
            map.put(arr[i], i);

        }
        System.out.println("No pair found that sums to target.");
    }
}
