class A {
    int age;

    public void show() {
        System.out.println("In sHOW");
    }

    // Static can only use in the inner class we cant do the static parent class (A)
    // static class B {
    class B {
        public void config() {
            System.out.println("In config");
        }
    }
}

public class InnerClass {
    public static void main(String[] args) {
        A obj = new A();
        obj.show();

        // A.B obj1 = new A.B(); // this is based on static
        A.B obj1 = obj.new B();
        obj1.config();
    }

}
