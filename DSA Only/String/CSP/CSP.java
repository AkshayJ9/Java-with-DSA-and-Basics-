/*
 2. Check if String is Palindrome
📝 Problem Statement:
Given a string s, check if it's a palindrome (reads the same forward and backward).

🔢 Input Format:
A single string s

🔙 Output Format:
"Yes" if it's a palindrome, otherwise "No"

⛓️ Constraints:
1 ≤ s.length ≤ 10⁵

📥 Sample Input:
    madam
📤 Sample Output:
    Yes

*/

// package CSP;

public class CSP {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter the String :");
        // String s = sc.nextLine();
        String s = "madam";

        int left = 0, right = s.length() - 1;
        boolean isPalindrome = true;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;

        }
        System.out.println(isPalindrome ? "Yes" : " No");
    }
}
