
public class FindMissNo {
    public static void main(String[] args) {

        // Scanner input = new Scanner(System.in);
        // System.out.println("Enter the list of array :");
        // int arr = input.nextInt();

        // int [] arr = new int[arr];

        int[] arr = { 1, 2, 3, 5, 6 };
        int n = arr.length + 1;
        int total = n * (n + 1) / 2;

        for (int num : arr) {
            total -= num;
        }
        System.out.println(total);

    }
}
