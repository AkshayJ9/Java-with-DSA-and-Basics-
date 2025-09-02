// Reverse A String 

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {

        Scanner Input = new Scanner(System.in);
        System.out.print("Enter the String ");
        String str = Input.nextLine();

        // String str;
        StringBuilder reverse = new StringBuilder(str).reverse();
        System.out.println(reverse);

    }
}