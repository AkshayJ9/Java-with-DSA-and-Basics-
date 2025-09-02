//  Encapsulation in java is a fundamental principal of object oriented programming(OOP) that bundles data and methods into a single unit,called a class . 

// This allows the class to hide its data and methods from other calsses.

// Getter : The Getter Method return the value of a Privete field.
// Setter : The Setter Assign a new value to a Private field.

class Human {
    private int age;
    private String name;

    // This is the Getter Method
    public int getAge() {
        return age;
    }

    // This is the Setter Method
    public void setAge(int a) {
        age = a;
    }

    // public void setAge(int age) {
    // this.age = age;
    // }

    public String getName() {
        return name;

    }

    public void setName(String n) {
        name = n;
    }
    // public void setName(String name) {
    // this.name = name;
    // }

}

public class encapsulation {

    public static void main(String args[]) {
        Human obj = new Human();
        obj.setAge(21);
        obj.setName("Akshay");
        System.out.println(obj.getName() + " : " + obj.getAge());

    }
}