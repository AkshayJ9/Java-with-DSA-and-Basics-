// Enum : An Enumeration (enum for short) in java is a special data type which contains a set of predefined constants.
// You'll usually use an enum when dealing with values that aren't required to change,like days of the week, seasons of the year, colors,and so on.. 

enum Laptop {
    // Here we are created a object in same class with the help of enum for that we
    // will use the private access specifier
    Macbook(2000), XPS(2200), Surface(1800), ThinkPad(2500);

    private int price;

    // Constructor for taking the price for the laptops
    private Laptop(int price) {
        this.price = price;
    }

    // Getter : in that condition the getter is featch the price of laptops from
    // instance (private) variable
    public int getPrice() {
        return price;
    }

    // Setter : it set the values of laptops
    public void setPrice(int price) {
        this.price = price;
    }

}

public class EnumClass {
    public static void main(String[] args) {

        // Laptop lap = Laptop.Macbook;
        // System.out.println(lap + ":" + lap.getPrice());

        for (Laptop lap : Laptop.values()) {
            System.out.println(lap + " :" + lap.getPrice() + "$");
        }

    }
}
