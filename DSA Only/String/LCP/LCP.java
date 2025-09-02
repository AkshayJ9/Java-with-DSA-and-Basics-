/*
Longest Common Prefix
Problem:
Find the longest common prefix string among an array of strings.
Example:
Input: "flower","flow","flight" 
Output: "fl"

Approach:
Sort the array and compare first and last strings.

*/

package LCP;

import java.util.Arrays;
 
public class LCP {
    public static String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0)
            return "";
        Arrays.sort(strs);
        String first = strs[0], last = strs[strs.length - 1];
        int i = 0;
        while (i < first.length() && i < last.length() && first.charAt(i) == last.charAt(i)) {
            i++;
        }
        return first.substring(0, i);
    }

    public static void main(String[] args) {
        String[] input = { "flower", "flow", "flight" };
        System.out.println("Longest Common Prefix: " + longestCommonPrefix(input));
    }
}
