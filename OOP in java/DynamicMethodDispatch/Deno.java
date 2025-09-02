class Computer {

}

class Laptop extends Computer {

}

class A {
    public void show() {

        System.out.println("In A show");
    }
}

class B extends A {

    public void show() {

        System.out.println("In B Show");
    }
}

class C extends A {
    public void show() {
        System.out.println("In C Show");
    }
}

public class Deno {
    public static void main(String[] args) {

        // this is the runtime polymorphism (Overriding)

        // here is the case of same method name with different behaviour called Dynami
        // Method Dispatch

        A obj = new A();
        obj.show();

        obj = new B();
        obj.show();

        obj = new C();
        obj.show();

        // obj = new D(); // this is only works when inheritance is occured but here is
        // the runtime polymorphism (overriding)

    }
}