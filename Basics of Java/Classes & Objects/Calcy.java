
import java.util.Scanner;

class Calculator {
    public int add(int a, int b) {
        int r = a + b;
        return r;
    }

    public int delete(int a, int b) {
        int d = a - b;
        return d;

    }

    public int mul(int a, int b) {
        int m = a * b;
        return m;
    }

    public int div(int a, int b) {
        int d = a / b;
        return d;
    }
}

public class Calcy {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);
        System.out.print("Enter the FIRST number :");
        int num1 = Input.nextInt();
        System.out.print("Enter the SECOND number :");
        int num2 = Input.nextInt();

        // int num1 = 4;
        // int num2 = 6;

        Calculator cal = new Calculator();
        int result1 = cal.add(num1, num2);
        int result2 = cal.delete(num1, num2);
        int result3 = cal.mul(num1, num2);
        int result4 = cal.div(num1, num2);

        System.out.println("Addition is : " + result1);
        System.out.println("Substraction is : " + result2);
        System.out.println("Multiplication is : " + result3);
        System.out.println("Division is : " + result4);

        Input.close();
    }
}
