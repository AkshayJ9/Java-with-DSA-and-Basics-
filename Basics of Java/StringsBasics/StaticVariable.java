class Mobile {
    String brand;
    int price;
    static String name;

    public void show() {
        System.out.println(brand + " : " + price + " : " + name);
    }
}

public class StaticVariable {
    public static void main(String[] args) {
        Mobile obj1 = new Mobile();
        obj1.brand = "Apple";
        obj1.price = 1500;
        Mobile.name = "SmartPhone";

        Mobile obj2 = new Mobile();
        obj2.brand = "Samsung";
        obj2.price = 1700;
        Mobile.name = "SmartPhone";

        // this is the static variable object so thats why its change all the objects
        // name due to static
        // its declared in Mobile class

        // in static variable we want to access with the name of class else its also
        // works using objects but its not good learning

        obj1.name = "Phone";
        // obj1.brand = "xyz";

        obj1.show();
        obj2.show();

    }
}
