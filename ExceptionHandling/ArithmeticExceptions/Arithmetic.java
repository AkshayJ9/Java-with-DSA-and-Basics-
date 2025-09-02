package ArithmeticExceptions;

public class Arithmetic {
    public static void divisiondemo(int dividend, int divisor) throws ArithmeticException {
        System.out.println("The Result is :" + dividend / divisor);
    }

    public static void main(String[] args) {
        divisiondemo(10, 0);
    }
}
