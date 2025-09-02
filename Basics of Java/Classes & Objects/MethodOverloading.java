
// Method overloading is a feature that allows a class to have more than one method having the same name, if their argument lists are different. It is similar to constructor overloading in Java, that allows a class to have more than one constructor having different argument lists.

// Method overloading is a type of static polymorphism. It is also known as compile-time polymorphism. It is achieved by the compiler by changing the method signature.

// Method overloading is used to add more to the behavior of methods. It provides a way to achieve compile-time polymorphism.

class Calculator {
    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // In the methods have same names but different in parameters called Method
    // Overloading.
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, int b) {
        return a + b;
    }
}

public class MethodOverloading {
    public static void main(String args[]) {

        Calculator obj = new Calculator();
        int r1 = obj.add(3, 4, 8);
        System.out.println(r1);

    }
}
