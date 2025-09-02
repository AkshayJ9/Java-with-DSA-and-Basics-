/*
11. Longest Palindromic Substring
Problem Statement:
Given a string s, return the longest palindromic substring in s.

Example 1:
Input: "babad"
Output: "bab" or "aba"


Approach:
Expand around center. Every character and gap between characters can be the center of a palindrome. Check all and expand to find the longest.

*/

package LPS;

public class LPS {
    public static String main(String s) {
        if (s == null || s.length() < 1)
            return "";
        int start = 0, end = 0;

        for (int i = 0; i < s.length(); i++) {
            int len1 = expandFromCenter(s, i, i); // Odd length
            int len2 = expandFromCenter(s, i, i + 1); // Even length
            int len = Math.max(len1, len2);

            if (len > end - start) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }
        return s.substring(start, end + 1);
    }

    private static int expandFromCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }

    public static void main(String[] args) {
        String s = "babad";
        System.out.println("Longest Palindromic Substring: " + main(s));
    }
}
