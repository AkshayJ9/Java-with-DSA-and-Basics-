
class A {
    public void show() throws ClassNotFoundException {
        Class.forName("Calc");
    }
}

public class DukingExcThrows {

    static {
        System.out.println("Class Loaded");
    }

    // in main method Whenever we dont want to use the try catch block in that
    // situation we will
    // use the throws keyword

    public static void main(String[] args) throws ClassNotFoundException {
        A obj = new A();
        obj.show();

        // try {
        // obj.show();
        // } catch (ClassNotFoundException ex) {
        // }
    }
}
