
public class ExceHand {

    public static void main(String args[]) {
        // int i = 0;
        // int j = 10;

        int i = 0;
        int j = 0;

        try {
            j = 18 / i;
        } catch (Exception e) { // it will only used in only in case of exception otherwise catch block is skip
            System.out.println("Someting went wrong...");
        }
        System.out.println(j);
        System.out.println("Bye");

    }

}
