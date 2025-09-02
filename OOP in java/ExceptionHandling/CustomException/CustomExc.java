
class AkshayException extends Exception { // we will extends exception or runtimeexception as well

    // Here i will create a constructor
    public AkshayException(String string) {
        super(string);
    }
}

public class CustomExc {
    public static void main(String[] args) {

        int i = 20;
        int j = 0;

        try {
            j = 18 / i;
            if (j == 0)
                throw new AkshayException("I dont want to print zero");

        } catch (AkshayException e) {
            j = 18 / 1;
            System.out.println("Thats the default output " + e);

        } catch (Exception e) {
            System.out.println("Something Went wrong.." + e);
        }

        System.out.println(j);
    }
}
