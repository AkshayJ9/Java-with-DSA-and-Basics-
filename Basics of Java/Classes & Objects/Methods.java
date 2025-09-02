/*
In Java: Everything is inside a class, so there is no true "function." The term "method" is used instead.

In other languages: A function can be standalone or tied to a class (as a method).

If you're working in Java, simply think of methods as Java's way of implementing functions, always tied to a class or object.
*/

class Computer {
    public void playMusic() {
        System.out.println("Music Playing...");
    }

    public String getMeAPen(int cost) {
        if (cost > 10) {

            return "Pen";
        }
        return "Nothing";
    }
}

public class Methods {
    public static void main(String args[]) {
        // System.out.println("Enter the num : ");

        Computer obj = new Computer();
        obj.playMusic();
        String str = obj.getMeAPen(20);
        System.out.println(str);

    }

}
