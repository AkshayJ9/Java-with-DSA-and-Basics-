// Count the Occurrence of a character in a string 

// How many character in that String either duplicate or single it shown their count 
public class CharCount {
    public static void main(String[] args) {
        String str = "Automation";
        char ch = 'm';
        int count = 0;

        for (char c : str.toCharArray()) {
            if (c == ch) {
                count++;
            }
        }
        System.out.print(count);
    }
}
