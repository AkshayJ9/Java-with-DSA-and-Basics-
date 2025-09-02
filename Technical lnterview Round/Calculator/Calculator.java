
import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter First Number :");
        double num1 = input.nextDouble();

        System.out.print("Enter the second Number :");
        double num2 = input.nextDouble();

        System.out.print("Enter Operation(+,-,*,/):");
        char Operation = input.next().charAt(0);
        double result;

        switch (Operation) {
            case '+':
                result = num1 + num2;
                break;

            case '-':
                result = num1 - num2;
                break;

            case '*':
                result = num1 * num2;
                break;

            case '/':
                result = num1 * num2;
                break;

            default:
                throw new IllegalArgumentException("Invalid Operation ");
        }
        System.out.println("Result :" + result);

    }
}
