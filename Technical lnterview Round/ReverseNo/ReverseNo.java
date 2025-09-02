
// import java.util.Scanner;

// public class ReverseNo {
//     public static void main(String[] args) {
//         System.out.println("This is the Reverse Number :");
//         // int num = 12345, reverse = 0;

//         Scanner Input = new Scanner(System.in);
//         System.out.println("Enter the Number :");
//         int num = Input.nextInt(), reverse = 0;

//         while (num != 0) {
//             reverse = reverse * 10 + num % 10;
//             num = num / 10;
//         }
//         System.out.println(reverse);

//     }
// }

public class ReverseNo {
    public static String reverse(String str) {
        StringBuilder reversed = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed.append(str.charAt(i));
        }
        return reversed.toString();
    }

    public static void main(String[] args) {
        System.out.println(reverse("Akshay")); // Output: yahskA
    }
}
