
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TryWithFinally {

    public static void main(String[] args) throws NumberFormatException, IOException {

        int num = 0;
        BufferedReader br = null;
        try {
            br = new BufferedReader(new InputStreamReader(System.in));
            num = Integer.parseInt(br.readLine());
            System.out.println(num);

        }

        // Whenever you want to close the resource in that situation we will use the
        // finally
        finally {
            br.close();
        }

    }

}
