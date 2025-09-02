package Packages;
// We are learning or prcticing the access modifiers 

import Packages.tools.A;

// import Packages.tools.AddvCalc;
// import Packages.tools.Calcss;
// import Packages.tools.* // it also works 

public class Demmo {

    public static void main(String[] args) {
        // Calcss obj = new Calcss();
        // AddvCalc obj1 = new AddvCalc();

        A obj = new A();
        System.out.println(obj.marks);

    }
}
