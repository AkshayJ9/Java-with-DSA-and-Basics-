
public class ExceptionThrowsKeyword {

    public static void main(String[] args) {
        int i = 20;
        int j = 0;

        int nums[] = new int[5];
        String str = null;
        try {

            j = 18 / i;
            if (j == 0) {
                throw new ArithmeticException("I dont want to print zero"); // this the cunstructor
                // throw keyword
            }

        } catch (ArithmeticException e) {
            System.out.println("thats the default output.");
        } catch (Exception e) {
            System.out.println("Something went Wrong..." + e);
        }
        System.out.println(j);
        System.out.println("Bye");
    }
}
