class A {
    public void show() {
        System.out.println("In A Show");
    }

    public void config() {
        System.out.println("In A config");
    }

}

// B = subclass , extends = inheritance , A = superclass
class B extends A {

    public void show() {
        System.out.println("In B Show");
    }

}

// Method Overriding is a feature in java that allows a subclass to provide its
// own implementation of a method that is already defined in its superclass.

public class MethodOverRiding {
    public static void main(String[] args) {

        B obj = new B();
        obj.show();
        // obj.show1();
        obj.config();
    }
}
