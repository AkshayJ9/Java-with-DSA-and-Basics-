
import java.util.Scanner;

// package PrimeNoInRange;

public class PrimeNoRng {
    public static void main(String[] args) {

        // Start Range
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the Starting Range");
        int start = input.nextInt();

        // End Range

        Scanner input1 = new Scanner(System.in);
        System.out.println("Enter the Ending Range");
        int end = input1.nextInt();

        // int start = 10, end = 50;

        for (int num = start; num <= end; num++) {
            boolean isPrime = true;
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime && num > 1) {
                System.out.print(num + ",");
            }
        }
    }
}
