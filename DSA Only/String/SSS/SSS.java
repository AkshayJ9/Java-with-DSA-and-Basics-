/*
 1. Difference between String, StringBuilder, and StringBuffer
Approach:

String is immutable

StringBuilder is mutable (not thread-safe)

StringBuffer is mutable and thread-safe
*/

public class SSS {
    public static void main(String[] args) {

        // String
        String s = "Hello";
        s = s.concat(" World");
        System.out.println("String :" + s);

        // String Builder
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        System.out.println("StringBuilder :" + sb);

        // String Buffer
        StringBuffer sf = new StringBuffer("Hello");
        sf.append(" World");
        System.out.println("StringBuffer : " + sf);
    }
}