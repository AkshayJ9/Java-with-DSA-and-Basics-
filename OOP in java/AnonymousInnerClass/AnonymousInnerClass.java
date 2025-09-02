// Anonymous Inner Class 

class A {
    public void show() {
        System.out.println("In Show A");
    }
}

public class AnonymousInnerClass {
    public static void main(String[] args) {

        // This is the Anonymous Inner Class
        A obj = new A() {
            public void show() {
                System.out.println("In a new show");
            }
        };

        obj.show();

    }
}
