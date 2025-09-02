
public class VowelsConsonentCount {
    public static void main(String[] args) {
        // Scanner Input = new Scanner(System.in);
        // System.out.print("Enter the String To check :");
        // String str = Input.nextLine();


        String str = "javascript";
        int vowels = 0, consonants = 0;
        for (char c : str.toCharArray()) {
            if ("aeiouAEIOU".indexOf(c) != -1) {
                vowels++;
            } else if (Character.isLetter(c)) {
                consonants++;
            }
        }

        System.out.println("Vowels :" + vowels + ", Consonants:" + consonants);
    }
}


// prime number check 

public