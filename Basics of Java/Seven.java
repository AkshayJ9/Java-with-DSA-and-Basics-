public class Seven {
    public static void main(String[] args) {
        double x = 8.8;
        double y = 9.8;

        int a = 8;
        int b = 6;


        // Logical Operators in java 

        /*
            &&(AND) -> if any single condition is false then overall o/p is False
            
            ||(OR)  -> if any single condition is True then overall o/p is True
            
            !(NOT)  -> the condition is True if we use it then out condition is replace with False condition 

        */

        boolean result = x <= y || a <= b;
        System.out.println(!result);
    }
}
