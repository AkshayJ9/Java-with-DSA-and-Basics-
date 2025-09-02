public class Eight {
    public static void main(String args[]) {

        int a = 87;
        int b = 19;
        int c = 10;
        if (a > b && a > c  ) {
            System.err.print("The Value of A is Greater : ");
            System.out.print(a);
        }
        else if(b > c ){
            System.out.print("The Value of B is Greater : ");
            System.out.print(b);
        }
        else {
            System.out.print("The Value of C is Greater : ");
            System.out.print(c);
        }
    }
}
