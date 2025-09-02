/*
2. What is String immutability?
Approach:

A String value cannot be modified once created.

Operations return a new object.

java
Copy


*/

package SI;

public class SI {

    public static void main(String[] args) {
        String s = "Java";
        s.concat(" Script"); // Doesn't change s
        System.out.println(s); // Java

        s = s.concat("Script"); // Now reassigned
        System.out.println(s); // JavaScript
    }
}
