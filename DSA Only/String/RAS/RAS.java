/*
1. Reverse a String
📝 Problem Statement:
Given a string s, reverse the characters of the string without using built-in reverse() methods.

🔢 Input Format:
A single line string s

🔙 Output Format:
The reversed string

⛓️ Constraints:
1 ≤ s.length ≤ 10⁵

📥 Sample Input:

hello
📤 Sample Output:

olleh

*/
// package RAS;

import java.util.Scanner;

public class RAS {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the String :");
        String s = sc.nextLine();
        // String s = "Hello";
        StringBuilder reversed = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) {
            reversed.append(s.charAt(i));
        }
        System.out.println("The Reversed String :" + reversed.toString());
    }
}