// Mutable String : In Mutable String we can change the object

// IMMutable String : In IMMutable String we can't "Change" the Object those already declared

// Now this the example of Immutable String

public class Two {
    public static void main(String[] args) {
        String name = "akshay ";
        name = name + " Jadhav ";
        System.out.println("Hello " + name);

        String s1 = "Akshay ";
        String s2 = "Akshay ";

        System.out.println(s1 == s2);
    }
}
