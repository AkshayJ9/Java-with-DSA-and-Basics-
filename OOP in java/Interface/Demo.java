
interface A {
    int age = 21; // this is static and final
    String area = "Mumbai";

    void show();

    void config();

}

class B implements A {
    public void show() {
        System.out.println("In show");
    }

    public void config() {
        System.out.println("In config");
    }
}

public class Demo {
    public static void main(String[] args) {

        A obj;
        obj = new B();
        obj.show();
        obj.config();

        // A.area = "Hydrabad";
        System.out.println(A.area);
    }
}
