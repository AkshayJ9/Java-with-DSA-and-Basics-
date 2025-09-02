/*
Implement strStr() (Substring Search)
Problem Statement: Return the index of the first occurrence of needle in haystack, or -1 if not found.

Example:
Input: "hello", "ll"
Output: 2

🧠 Approach:
Use String.indexOf() (inbuilt).

Or simulate it manually using two pointers.

*/

package IS;

import java.util.Scanner;

public class IS {
    public static int strStr(String H, String N) {
        if (N.isEmpty())
            return 0;
        for (int i = 0; i <= H.length() - N.length(); i++) {
            if (H.substring(i, i + N.length()).equals(N)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the main String H:");
        String H = sc.nextLine();

        System.out.println("Enter the Substring N to Search in H: ");
        String N = sc.nextLine();
        // String H = "Hello", N = "ll";
        System.out.println("Index of 'll' :" + strStr(H, N));
        sc.close();
    }
}
