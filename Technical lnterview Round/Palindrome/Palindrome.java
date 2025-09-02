
public class Palindrome {
    public static void main(String[] args) {

        // Scanner Input = new Scanner(System.in);
        // System.out.print("Enter the Palindrome String :");
        // String str = Input.nextLine();
        String str = "RACE";

        String reverse = new StringBuilder(str).reverse().toString();
        System.out.println(str.equals(reverse));

        if (str.equals(reverse)) {
            System.out.println("Its a Palindrome");
        } else {
            System.out.println("This is not Palindrome");
        }
    }
}
