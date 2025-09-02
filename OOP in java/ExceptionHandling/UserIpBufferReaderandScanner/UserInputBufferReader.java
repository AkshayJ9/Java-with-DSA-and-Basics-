
import java.io.IOException;

public class UserInputBufferReader {

    public static void main(String args[]) throws IOException {

        System.out.println("Enter the Number/String :");
        // when we enter the string like A then it will shown the Ascci value
        int num = System.in.read(); // the read method is make this magic

        // if we dont want to print the asci value then we do (num - 48) it will
        // substract the ascci value from our entered value

        System.out.println(num - 48);

        // but in this case if we entered the to values then it shows the single value
        // like enterd the 74 = 7 it shows that output
        // for overcome that problem with the help of "BufferedRender"

    }
}
