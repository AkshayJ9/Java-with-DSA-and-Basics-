
import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {

        // int num = 10;

        Scanner input = new Scanner(System.in);
        System.out.print("Enter the Decimal NO :");
        int num = input.nextInt();
        String binary = Integer.toBinaryString(num);
        System.out.println(binary);
    }
}
