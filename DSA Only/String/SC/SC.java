/*
String Compression
Problem Statement: Given a string s, compress it using the counts of repeated characters. Return the compressed string only if it’s shorter than the original.

Example:
Input: "aabcccccaaa"
Output: "a2b1c5a3"

🧠 Approach:
Use a StringBuilder.

Iterate and count consecutive repeating characters.

Append the character and its count.

Return original string if compressed one is longer.
*/

package SC;

public class SC {
    public static String Compress(String s) {
        StringBuilder sb = new StringBuilder();
        int count = 1;
        for (int i = 1; i <= s.length(); i++) {
            if (i < s.length() && s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                sb.append(s.charAt(i - 1)).append(count);
                count = 1;
            }
        }
        return sb.length() < s.length() ? sb.toString() : s;

    }

    public static void main(String[] args) {
        String input = "aaabbbcaadddecc";
        System.out.println("Compressed :" + Compress(input));
    }

}
