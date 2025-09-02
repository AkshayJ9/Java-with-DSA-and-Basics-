
import java.util.Arrays;

public class MergeArrays {
    public static void main(String[] args) {
        int[] arr1 = { 4, 5, 7, 2, 1, 3, 6 };
        int[] arr2 = { 7, 9, 7, 8, 44, 1, 4 };

        int[] merged = new int[arr1.length + arr2.length];
        System.arraycopy(arr1, 0, merged, 0, arr1.length);
        System.arraycopy(arr2, 0, merged, arr1.length, arr2.length);

        // For sorting the merged array
        Arrays.sort(merged);

        // Print the merged and sorted array
        System.out.println(Arrays.toString(merged));

        // HashSet<Integer> = set = new HashSet<>();

        // for(int num : merged){
        // set.add(num);
        // }
        // System.out.println(set);
    }
}
