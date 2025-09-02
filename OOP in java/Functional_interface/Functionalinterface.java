// package Functional Interface;
@FunctionalInterface
interface A {
    void show();
}

class B implements A {
    public void show() {
        System.out.println("In show");
    }
}

public class Functionalinterface {
    public static void main(String[] args) {
        A obj = new A() {
            public void show() {
                System.out.println("In Show");
            }

        };
        obj.show();
    }
}
