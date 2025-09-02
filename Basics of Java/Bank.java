
import java.util.Scanner;

public class Bank {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the balance");
        double balance = sc.nextDouble();
        System.out.println("Enter the amount to withdraw");
        double amount = sc.nextDouble();
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdraw has been successful");
        } else {
            System.out.println("Withdraw has failed");
        }

        // double balance = 6000;
        // System.out.println("Amount to Withdraw");
        // double amount = 5000;

        // if (amount > 0 || amount > balance) {
        // System.out.println("Withdraw has failed");
        // } else {
        // balance = balance - amount;
        // System.out.println("Withdraw has been successful");
        // }

    }
}
