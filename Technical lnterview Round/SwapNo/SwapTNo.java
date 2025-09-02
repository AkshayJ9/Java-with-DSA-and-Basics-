
public class SwapTNo {
    public static void main(String[] args) {
        int a = 4, b = 20;

        // Scanner input = new Scanner(System.in);
        // System.out.print("a :");
        // var a = input.nextInt();

        // Scanner input1 = new Scanner(System.in);
        // System.out.print("b :");
        // var b = input.nextInt();

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.print("The Swaped No " + "a :" + a + "," + "b :" + b);

    }
}
