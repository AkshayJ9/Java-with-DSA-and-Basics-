/*
Reverse Words in a String
Problem Statement:
Given an input string s, reverse the order of the words.

Example:
Input: "the sky is blue"
Output: "blue is sky the"

🔍 Approach:
Split the string by spaces, reverse the array and join the words. Handle trimming of extra spaces.
*/

// package RWS;

public class RWS {
    public static String reverseWords(String s) {

        String[] words = s.trim().split("\\s+");
        StringBuilder reversed = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {
            reversed.append(words[i]);
            if (i != 0)
                reversed.append(" ");

        }
        return reversed.toString();
    }

    public static void main(String[] args) {
        String input = "The Sky Is Blue";
        System.out.println("Reversed Word :" + reverseWords(input));
    }
}
