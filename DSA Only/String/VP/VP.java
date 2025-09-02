/*
Valid Parentheses
Problem:
Check if a string containing only brackets is valid.
Example:
Input: "()[]{}" → Output: true

Approach:
Use a stack to match opening and closing brackets.


*/

package VP;

import java.util.Stack;

public class VP {
    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[')
                stack.push(ch);
            else {
                if (stack.isEmpty())
                    return false;
                char top = stack.pop();
                if ((ch == ')' && top != '(' ||
                        ch == '}' && top != '{' ||
                        ch == ']' && top != '['))
                    return false;

            }

        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String input = "(){}[]";
        System.out.println("Is Valid Parentheses :" + isValid(input));
    }
}
