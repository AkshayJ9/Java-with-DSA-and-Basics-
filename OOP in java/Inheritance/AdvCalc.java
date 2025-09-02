//Subclass : AdvCalc , Inheritance : extends , SuperClass : Calcs

public class AdvCalc extends Calcs {
    public int mul(int n1, int n2) {
        return n1 * n2;
    }

    public int div(int n1, int n2) {

        if (n2 == 0) {
            System.out.println("Division by Zero is not allowed");
            return 0;
        }

        return n1 / n2;

    }
}
