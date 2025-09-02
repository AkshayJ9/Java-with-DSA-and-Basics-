import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.Scanner;

public class UserIpBufferRender {
    public static void main(String[] args) throws Exception {
        System.out.println("Enter the number :");

        InputStreamReader in = new InputStreamReader(System.in);
        BufferedReader bf = new BufferedReader(in);

        int num = Integer.parseInt(bf.readLine());
        System.out.println(num);

        bf.close();

        // Scanner sc = new Scanner(System.in);
        // int num = sc.nextInt();
        // System.out.println(num);
    }

}
