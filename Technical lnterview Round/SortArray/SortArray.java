
import java.util.Arrays;

public class SortArray {
    public static void main(String[] args) {
        // Scanner Input = new Scanner(System.in);
        System.out.println("Enter the List of arrays :");
        int[] n = { 1, 2, 3, 4, 56, 8, 7, 9, 6, 3, 1, 5 };
        // int n = Input.nextInt();

        Arrays.sort(n);
        System.out.println(Arrays.toString(n));

        // int[] arr = { 5, 2, 8, 1, 3 };
        // int n = arr.length;
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter the number of elements to sort: ");
        // n = input.nextInt();

        // for (int i = 0; i < n - 1; i++) {
        // for (int j = 0; j < n - i - 1; j++) {
        // if (arr[j] > arr[j + 1]) {
        // // swap arr[j] and arr[j+1]
        // int temp = arr[j];
        // arr[j] = arr[j + 1];
        // arr[j + 1] = temp;
        // }
        // }
        // }

        // // Print sorted array
        // System.out.println("Sorted array:");
        // for (int i : arr) {
        // System.out.print(i + " ");
        // }
    }
}
