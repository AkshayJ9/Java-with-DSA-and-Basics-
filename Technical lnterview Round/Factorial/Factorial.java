
public class Factorial {
    public static void main(String[] args) {
        // Scanner Input = new Scanner(System.in);
        // System.out.println("Enter the NUmber to print the Factorial");
        // int n = Input.nextInt();
        int n = 5;
        int factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial = factorial * i;
        }
        System.out.println(factorial);
    }
}
