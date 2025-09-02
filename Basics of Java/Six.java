public class Six {
    public static void main(String[] args) {
        // Arithmetic Operators in Java

        int num1 = 7;
        int num2 = 5;
         
        int result0 = num1 + num2;
        int result1 = num1 - num2;
        int result2 = num1 / num2; // it gives only Quatient
        int result3 = num1 % num2; // it gives only Reminder
        int result4 = num1 * num2;
        System.out.println(result0);
        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);
        System.out.println(result4);
    
        System.out.println("\n");

// Increment
        int n1 = 7;
        // n1++;  // post-increment (fetch the value and then increment)
        ++n1;    // pre-increment  (Increment the value and then fetch)
        System.out.println(n1);
    
        // Decrement 
        int n2 = 6;
        n2--;
        // --n2;
        System.out.println(n2);
    
    }
}
