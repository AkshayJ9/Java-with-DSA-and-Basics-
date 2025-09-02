/*
First Unique Character in a String
Problem Statement: Given a string s, find the first non-repeating character and return its index. If it doesn't exist, return -1.

Example:
Input: "leetcode"
Output: 0

🧠 Approach:
Use a HashMap or an integer array (for lowercase only).

First pass to count characters.

Second pass to find the first with count = 1.
*/

// package FUCS;

public class FUCS {
    public static int FUC(String s) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i) - 'a'] == 1)
                return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        String input = "leetcode";
        System.out.println("First Unique Character Index: " + FUC(input));
    }
}
