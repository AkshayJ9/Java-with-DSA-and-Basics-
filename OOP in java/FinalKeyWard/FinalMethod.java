// Final Method = if we dont want anyone can override my method in that case we will make my method final  

class Calc {
    public final void show() {
        System.out.println("By Akshay");
    }

    public void add(int a, int b) {
        System.out.println(a + b);
    }

}

// here is override the method i don't want anyone override my method so i will
// make the method final

class AdvCalc extends Calc {
    // public void show() {
    // System.out.println("By John");
    // }
}

public class FinalMethod {
    public static void main(String[] args) {

        AdvCalc obj = new AdvCalc();
        obj.show();
        obj.add(5, 4);
    }
}
