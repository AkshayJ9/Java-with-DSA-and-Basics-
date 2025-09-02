
// Abstract with Anonymous class
abstract class A {
    public abstract void show();

}

public class AnonymousWithAbstract {

    public static void main(String a[]) {
        A obj = new A() {
            public void show() {
                System.out.println("In new Show");
            }
        };
        obj.show();
    }
}
