
import java.util.Scanner;

public class Demo {

    public static void main(String[] args) {

        // Exported Object
        AdvCalc obj = new AdvCalc();

        Scanner Input = new Scanner(System.in);
        System.out.println("\n");
        System.out.println("***This is the Inheritance Based Calculator***");
        System.out.println("\n");

        System.out.print("Enter first the Number : ");
        int n1 = Input.nextInt();

        System.out.print("Enter second the Number : ");
        int n2 = Input.nextInt();

        int r1 = obj.add(n1, n2);
        int r2 = obj.sub(n1, n2);
        int r3 = obj.mul(n1, n2);
        int r4 = obj.div(n1, n2);
        double r5 = obj.div(n1, n2);

        System.out.println(
                "Addtion : " + r1 + "\n" + "Substraction : " + r2 + "\n" + "Multiplication : " + r3 + "\n"
                        + "Division : " + r4 + "\n" + "Power : " + r5);
        Input.close();
    }
}

/*
 * 
 * AdvCalc -> Calcs
 * 
 * This is called single level Inheritance
 **********************************************
 * 
 * 
 * VeryAdvCal -> AdvCalc -> Calcs
 * 
 * This is called Multi level Inheritance
 * 
 */