class Mobile {
    String brand;
    int price;
    static String name;

    // The Java is not Follow the Sequence
    // This is the Static Block
    static {
        name = "Phone";
        System.out.println("In the Static Block");

    }

    public Mobile() {
        brand = "";
        price = 200;
        System.out.println("In Consructor");

    }

    public void show() {
        System.out.println(brand + " : " + price + " : " + name);
    }
}

public class StaticBlock {
    public static void main(String[] args) {

        // If we want to load the only static class in that situation we will use this
        // class with class

        Class.forName("Mobile");

        // Mobile obj1 = new Mobile();
        // obj1.brand = "Apple";
        // obj1.price = 798874;
        // Mobile.name = "SmartPhone";

        // Mobile obj2 = new Mobile();
        // obj2.brand = "Carboon";
        // obj2.price = 78844;
        // Mobile.name = "KeypadPhone";

        // Mobile.name = "Phone";

        // obj1.show();
        // obj2.show();

    }
}
