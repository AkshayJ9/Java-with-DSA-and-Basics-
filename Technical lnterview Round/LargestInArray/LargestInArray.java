public class LargestInArray {
    public static void main(String[] args) {
        int[] arr = { 1, 3, 4, 0, 5, 9, 2, 3 };
        int largest = arr[0];

        for (int num : arr) {
            if (num > largest) {
                largest = num;

            }
        }
        System.out.println(largest);
    }
}
