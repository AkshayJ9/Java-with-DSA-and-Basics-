/*

Count and Say
Problem Statement: Given an integer n, generate the nth term of the "Count and Say" sequence.

Example:
Input: 4
Output: "1211"

🧠 Approach:
Build the sequence iteratively.

For each term, count occurrences of each digit and describe it.

*/

class CAS {
    public static String cAS(int n) {
        String result = "1";
        for (int i = 1; i < n; i++) {
            StringBuilder sb = new StringBuilder();
            int count = 1;
            for (int j = 1; j < result.length(); j++) {
                if (result.charAt(j) == result.charAt(j - 1)) {
                    count++;
                } else {
                    sb.append(count).append(result.charAt(j - 1));
                    count = 1;
                }
            }
            sb.append(count).append(result.charAt(result.length() - 1));
            result = sb.toString();
        }
        return result;
    }

    public static void main(String[] args) {
        int n = 3;
        System.out.println("Count and Say (n=4): " + cAS(n));
    }
}
