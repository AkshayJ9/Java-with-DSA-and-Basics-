
import java.util.Scanner;

public class PascalTriangle {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the Number to Print Pascal Triangle :");
        int row = input.nextInt();

        // int row = 5;d

        for (int i = 0; i < row; i++) {
            int num = 1;
            System.out.format("%" + (row - i) * 2 + "s", "");

            for (int j = 0; j <= i; j++) {
                System.out.format("%4d", num);
                num = num * (i - j) / (j + 1);

            }
            System.out.println();
        }

    }
}
