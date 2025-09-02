class Calculator {

    // int a;
    public int add(int n1, int n2) {

        int r = n1 + n2;
        return r;

    }
}

public class Demo {
    public static void main(String[] args) {

        int num1 = 4;
        int num2 = 5;

        // Object creation for Calculator class

        Calculator calc = new Calculator(); // Object creation
        int result = calc.add(num1, num2);

        System.out.println("Result: " + result);
    };
};