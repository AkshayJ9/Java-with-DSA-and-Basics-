public class SelectionSort {
    public static void main(String[] args) {
        int arr[] = { 9, 7, 4, 1, 0, 2, 5, 6, 3, 8 };
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
        System.out.print("Selection Sort :");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
