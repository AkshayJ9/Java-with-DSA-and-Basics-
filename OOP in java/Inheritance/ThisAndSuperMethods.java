// This program is an example of this and super methods in java

class A { // A is a super class
    public A() {

        super(); // the super keyward is alwase here it we can't declared it by default
        System.out.println("In A");
    }

    public A(int n) {
        super();
        System.out.println("In A int");
    }

}

class B extends A { // B is a sub-class
    public B() {

        super(); // the super keyward is alwase here it we can't declared it by default
        System.out.println("In B");
    }

    // Due to Parametarized Contructor we want to assign the integer value in the
    // object then it works else not
    public B(int n) { // This is a Parametarized Constructor

        /*
         * The this() method in Java is a special form of the this keyword that is used
         * to call another constructor of the same class. It helps in constructor
         * chaining, which is the process of using one constructor to initialize a class
         * and then calling another constructor in the same class to perform additional
         * initializations.
         */
        this();
        System.out.println("In B int");
    }
}

public class ThisAndSuperMethods {

    public static void main(String args[]) {
        B obj = new B(); // default constructor

        // A obj = new A(8);
        // B obj = new B(5); // now we assign the integer value it should work
    }

}