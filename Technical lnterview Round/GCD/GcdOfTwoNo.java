
import java.util.Scanner;

class GcdOfTwoNo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number :");
        int a = input.nextInt();
        int b = input.nextInt();

        // int a = 60, b = 48;
        while (b != 0) {
            int temp = b;

            b = a % b;
            a = temp;
        }
        System.out.println(a);
    }
}

// import java.util.Scanner;

// // package GCD;

// public class GcdOfTwoNo {
// public static void main(String[] args) {
// // int a, b;

// Scanner Input = new Scanner(System.in);
// System.out.print("Enter the number A & B :");
// int a = Input.nextInt();
// int b = Input.nextInt();

// if (a > b) {
// System.out.println("Gratest Number is "+a);
// } else {
// System.out.println("Gratest Number is "+b);
// }
// }
// }
