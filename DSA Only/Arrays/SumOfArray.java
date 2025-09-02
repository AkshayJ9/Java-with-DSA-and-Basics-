
import java.util.Scanner;

public class SumOfArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the Size of Array : ");
        int size = scanner.nextInt();

        int array[] = new int[size];
        int sum = 0;
        System.out.print("Enter the Element of the array : ");
        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextInt();
        }
        for (int i = 0; i < array.length; i++) {
            sum = sum + array[i];
        }
        System.out.println("sum = " + sum);

    }
}
