// TypeCasting
// Typecasting is the process of converting the value of a single data type (such as an integer [int], float, or double) into another data type. This conversion is done either automatically or manually. The compiler performs the automatic conversion, and a programmer does the manual conversion.

// Upcasting  
// Upcasting refers to typecasting a child object to a parent object.

// DownCasting
// Downcasting provides casting a parent object to a child object.

/* 
  Parent                    Parent
    ^                        ^  |
    |                        |  |
    | extends     UpCasting  |  |  DownCasting
    |                        |  V
  Child                      Child


*/

import MultiThread.A;
import MultiThread.B;

class A {
    public void show1() {
        System.out.println("In A Show");
    }

}

class B extends A {
    public void show2() {
        System.out.println("In B Show");
    }
}

public class UpcastingDownCasting {
    public static void main(String[] args) {

        // This is UpCasting
        // the obj is parent to downcast the object of B (child)
        A obj = (A) new B();
        obj.show1();

        // This is DownCasting
        B obj1 = (B) obj;
        obj1.show2();
    }
}
