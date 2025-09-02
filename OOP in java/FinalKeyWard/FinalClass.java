
// final class = if i make the class as final then i will not Inherit(extends) that class  
// Once u make the class final u r stoping the inheritance
// everyone can use your class if u not make it final 

final class Calc {
    public void show() {
        System.out.println("in Calc Show");
    }

    public void add(int a, int b) {
        System.out.println(a + b);
    }
}

// class AdvCalc extends Calc {

// }

public class FinalClass {
    public static void main(String[] args) {

        Calc obj = new Calc();
        obj.show();
        obj.add(5, 8);
    }
}
