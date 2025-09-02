// Loops in java
// 1. While loop
// 2. Do While loop
// 3. For Loop

// For loop in JAVA

public class Eleven {
    public static void main(String args[]) {

        // Using for loop we solve a Problem

        System.out.println("\n");
        System.out.println("The For Loop Start Here");

        for (int i = 1; i <= 7; i++) {

            System.out.println("\n");
            System.out.println(" DAY " + i);

            for (int x = 1; x <= 9; x++) {
                System.out.println(" " + (x + 8) + " - " + (x + 9));
            }
        }

        System.out.println("\n");
        System.out.println("The While Loop Start Here");

        // Nested While looop

        int j = 1;
        while (j <= 5) {

            System.out.println(j + " Akshay ");
            int k = 1;
            while (k <= 5) {
                System.out.println("Hello " + k);
                k++;
            }
            j++;
        }
        System.out.println("Bye " + j);

        System.out.println("\n");
        System.out.println("Do While Loop is Started ");

        // The Do While loop is execute at least once then check other conditions
        int l = 5;
        do {

            System.out.println("Hi " + l);
            l++;

        } while (l <= 10);

    }

}
