// Method 1

// class InitilizeArray {
//     public static void main(String args[]) {

//         int a[] = { 10, 20, 30, 40, 50 };
//         for (int i = 0; i < a.length; i++) {

//             System.out.println(a[i]);
//         }

//     }
// }

// Method 2

class InitilizeArray {
    public static void main(String args[]) {

        int[] numbers = new int[5];
        numbers[0] = 1;
        numbers[1] = 2;
        numbers[2] = 3;
        numbers[3] = 4;
        numbers[4] = 5;

        int sum = 0;
        // System.out.println(numbers[4]);

        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i];
            // System.out.println(numbers[i]);
        }
        System.out.println("Sum of all Array = " + sum);

    }
}