
import java.util.Scanner;

// Find the Factorial of a Number using Recursion

public class FactorialRecursion {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int num = input.nextInt();

        // int num = 5;
        System.out.println(factorial(num));

    }

    static int factorial(int n) {
        if (n == 0)
            return 1;
        return n * factorial(n - 1);
    }
}
