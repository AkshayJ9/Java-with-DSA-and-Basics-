// A jagged array is an array of arrays in which the sub-arrays can have different lengths. This makes it flexible for scenarios where you don't need each row to have the same number of elements, saving memory and improving performance for uneven data structures.

public class JaggedArray {
    public static void main(String[] args) {
        int num[][] = new int[3][];

        num[0] = new int[3];
        num[1] = new int[5];
        num[2] = new int[4];

        for (int i = 0; i < num.length; i++) {
            for (int j = 0; j < num[i].length; j++) {
                num[i][j] = (int) (Math.random() * 10);
            }
        }
        // This is an Enhance For Loop
        for (int n[] : num) {

            for (int m : n) {
                System.out.print(m + " ");
            }
            System.out.println();
        }
    }
}
