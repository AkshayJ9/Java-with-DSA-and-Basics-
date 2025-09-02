
// @FunctionalInterface // Optional but recommended

// The lambda Expression is only works with the functional Interface only else
// its not work

interface A {
    void show(int i, int j);
    // if we passes the values in show method then it still works properly
}

public class LambdaExpression {
    public static void main(String[] args) {

        A obj = (i, j) -> System.out.println("In sum :" + (i + j));
        // with the help of lambdaexpression we will do arithmetic operation in this way
        obj.show(5, 2);
    }
}