public class MultidimentionalArray {
    public static void main(String[] args) {
        int num[][] = new int[3][4];
        System.out.println("This is a Multidimensional Array ");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                num[i][j] = (int) (Math.random() * 10);
            }
        }

        // for (int i = 0; i < 3; i++) {
        // for (int j = 0; j <= 3; j++) {
        // System.out.print(num[i][j] + " ");
        // }
        // System.out.println();
        // }

        // This is an Enhance For Loop
        for (int n[] : num) {
            for (int m : n) {
                System.out.print(m + " ");
            }
            System.out.println();
        }

    }
}
