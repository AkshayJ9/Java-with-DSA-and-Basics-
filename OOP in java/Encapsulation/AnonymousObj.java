
class A {

    public A() {
        System.out.println("Object Created");

    }

    public void show() {
        System.out.println("In A Show ");
    }
}

public class AnonymousObj {

    public static void main(String[] args) {

        // new A(); // anonymous object

        // A obj = new A(); // anonymous object
        // obj.show();

        new A().show();

    }
}
