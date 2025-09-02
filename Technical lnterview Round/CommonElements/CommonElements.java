// Find the Common Elements in Two Arrays

import java.util.HashSet;

public class CommonElements {

    public static void main(String[] args) {

        System.out.println("This are Common Elements in both of array");
        int[] arr1 = { 1, 2, 3, 4, 5 };
        int[] arr2 = { 3, 4, 5, 6, 7, 8, 9, 4, 5, };

        HashSet<Integer> set = new HashSet<>();
        for (int num : arr1) {
            set.add(num);

        }
        for (int num : arr2) {
            if (set.contains(num)) {

                System.out.print(num + " ");

            }
        }
    }
}
